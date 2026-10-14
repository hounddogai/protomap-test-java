package com.acme.finance.regreport.validation.manifest;

import java.util.Map;

public record CountryValidationClaimAdjuster(Map<String, Double> factors) implements ValidationClaimFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(ValidationClaim item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
