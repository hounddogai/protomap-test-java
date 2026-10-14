package com.acme.finance.regreport.attestation.claim;

import java.util.ArrayList;
import java.util.List;

public record LegacyAttestationClaimRequiredCodeRule(String message) implements LegacyAttestationClaimRule {
    @Override
    public List<String> check(LegacyAttestationClaim item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
