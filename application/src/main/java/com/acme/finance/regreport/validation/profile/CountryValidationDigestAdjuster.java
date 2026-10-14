package com.acme.finance.regreport.validation.profile;

import java.util.Map;

public record CountryValidationDigestAdjuster(Map<String, Double> factors) implements ValidationDigestAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(ValidationDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
