package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.ArrayList;
import java.util.List;

public record FallbackAttestationThresholdLimitRangeRule(int min, int max) implements FallbackAttestationThresholdRule {
    @Override
    public List<String> check(FallbackAttestationThreshold item) {
        int value = item.getLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
