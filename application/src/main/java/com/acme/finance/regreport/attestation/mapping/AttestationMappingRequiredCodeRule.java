package com.acme.finance.regreport.attestation.mapping;

import java.util.ArrayList;
import java.util.List;

public record AttestationMappingRequiredCodeRule(String message) implements AttestationMappingRule {
    @Override
    public List<String> check(AttestationMapping item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
