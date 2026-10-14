package com.acme.finance.regreport.attestation.tier;

import java.util.ArrayList;
import java.util.List;

public record AttestationRequestRequiredCategoryRule(String message) implements AttestationRequestRule {
    @Override
    public List<String> check(AttestationRequest item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
