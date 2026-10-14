package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.ArrayList;
import java.util.List;

public record FallbackAttestationThresholdRequiredTitleRule(
        String message) implements FallbackAttestationThresholdRule {
    @Override
    public List<String> check(FallbackAttestationThreshold item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
