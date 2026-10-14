package com.acme.finance.regreport.attestation.preference;

import java.util.Map;

public record RegionAttestationPreferenceAdjuster(
        Map<String, Double> factors) implements AttestationPreferenceAdjuster {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(AttestationPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
