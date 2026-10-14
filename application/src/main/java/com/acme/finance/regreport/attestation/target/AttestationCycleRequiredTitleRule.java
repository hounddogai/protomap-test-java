package com.acme.finance.regreport.attestation.target;

import java.util.ArrayList;
import java.util.List;

public record AttestationCycleRequiredTitleRule(String message) implements AttestationCycleRule {
    @Override
    public List<String> check(AttestationCycle item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
