package com.acme.finance.regreport.attestation.tier;

import java.util.ArrayList;
import java.util.List;

public record AttestationRequestTitleLengthRule(int maxLength) implements AttestationRequestRule {
    @Override
    public List<String> check(AttestationRequest item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
