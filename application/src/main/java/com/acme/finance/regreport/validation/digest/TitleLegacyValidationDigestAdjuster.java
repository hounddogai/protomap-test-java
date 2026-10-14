package com.acme.finance.regreport.validation.digest;

import java.util.Map;

public record TitleLegacyValidationDigestAdjuster(Map<String, Double> factors) implements LegacyValidationDigestStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(LegacyValidationDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
