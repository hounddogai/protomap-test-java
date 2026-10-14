package com.acme.finance.regreport.attestation.group;

import java.util.Map;

public record NameAdaptiveAttestationGroupAdjuster(
        Map<String, Double> factors) implements AdaptiveAttestationGroupFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(AdaptiveAttestationGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
