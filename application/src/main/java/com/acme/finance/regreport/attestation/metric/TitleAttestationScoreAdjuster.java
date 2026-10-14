package com.acme.finance.regreport.attestation.metric;

import java.util.Map;

public record TitleAttestationScoreAdjuster(Map<String, Double> factors) implements AttestationScoreAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(AttestationScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
