package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.Map;

public record SourceFallbackAttestationThresholdAdjuster(
        Map<String, Double> factors) implements FallbackAttestationThresholdStep {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(FallbackAttestationThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
