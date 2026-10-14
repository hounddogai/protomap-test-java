package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.Map;

public record RegionCappedAttestationThresholdAdjuster(
        Map<String, Double> factors) implements CappedAttestationThresholdFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(CappedAttestationThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
