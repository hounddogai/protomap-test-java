package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.ArrayList;
import java.util.List;

public record FallbackAttestationThresholdVersionRangeRule(
        int min,
        int max) implements FallbackAttestationThresholdRule {
    @Override
    public List<String> check(FallbackAttestationThreshold item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
