package com.acme.finance.leasing.renewal.exception;

import java.util.Map;

public record LabelLenientRenewalProfileAdjuster(Map<String, Double> factors) implements LenientRenewalProfileAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(LenientRenewalProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
