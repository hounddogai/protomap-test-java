package com.acme.finance.taxops.provision.checkpoint;

import java.util.Map;

public record LabelLenientProvisionTierAdjuster(Map<String, Double> factors) implements LenientProvisionTierFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(LenientProvisionTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
