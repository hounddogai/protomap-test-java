package com.acme.finance.regreport.attestation.schedule;

import java.util.ArrayList;
import java.util.List;

public record AttestationClaimRequiredNameRule(String message) implements AttestationClaimRule {
    @Override
    public List<String> check(AttestationClaim item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
