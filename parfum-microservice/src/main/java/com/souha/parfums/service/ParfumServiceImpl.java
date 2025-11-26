package com.souha.parfums.service;

import com.souha.parfums.dto.APIResponseDto;
import com.souha.parfums.dto.MarqueDto;
import com.souha.parfums.dto.ParfumDto;
import com.souha.parfums.entities.Parfum;
import com.souha.parfums.repos.ParfumRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@AllArgsConstructor
@Service
public class ParfumServiceImpl  implements ParfumService {
    private ParfumRepository parfumRepository;
    private APIClient apiClient;
    //private WebClient webClient;
    @Override
    public APIResponseDto getParfumById(Long id) {
        Parfum parfum =parfumRepository.findById(id).get();
        String dname;
       /* MarqueDto marqueDto = webClient.get()
                .uri("http://localhost:8090/api/marques/"+parfum.getMarqCode())
                .retrieve()
                .bodyToMono(MarqueDto.class)
                .block();*/
        MarqueDto marqueDto= apiClient.getMarqByCode(parfum.getMarqCode());
        if(marqueDto==null)
            dname="NOT AVAILABLE";
        else
            dname=marqueDto.getMarqName();
        ParfumDto parfumDto =new ParfumDto(parfum.getId(),
                parfum.getNomParfum(),
                parfum.getMarqCode(),
                dname
        );
        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setParfumDto(parfumDto);
        apiResponseDto.setMarqueDto(marqueDto);

        return apiResponseDto;
    }


}
