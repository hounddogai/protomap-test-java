package com.acme.finance.regreport.attestation.baseline;

import java.util.Map;

public record LabelAdaptiveAttestationEntryAdjuster(
        Map<String, Double> factors) implements AdaptiveAttestationEntryFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(AdaptiveAttestationEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
