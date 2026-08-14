package org.example.secu.domain.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record KakaoOAuth2DTO(String id,
                             @JsonProperty("kakao_account")KakaoAccount kakao_account) {
    public record KakaoAccount(Profile profile) {
    }
    public record Profile(String nickname) {
    }
}
