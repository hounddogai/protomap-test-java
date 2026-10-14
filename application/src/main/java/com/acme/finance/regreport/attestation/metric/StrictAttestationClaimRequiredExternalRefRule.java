package com.acme.finance.regreport.attestation.metric;

import java.util.ArrayList;
import java.util.List;

public record StrictAttestationClaimRequiredExternalRefRule(String message) implements StrictAttestationClaimRule {
    @Override
    public List<String> check(StrictAttestationClaim item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
