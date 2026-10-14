package com.acme.finance.regreport.attestation.target;

import java.util.ArrayList;
import java.util.List;

public record AttestationCycleRequiredCodeRule(String message) implements AttestationCycleRule {
    @Override
    public List<String> check(AttestationCycle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
