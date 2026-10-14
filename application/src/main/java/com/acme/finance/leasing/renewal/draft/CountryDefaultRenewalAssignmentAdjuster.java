package com.acme.finance.leasing.renewal.draft;

import java.util.Map;

public record CountryDefaultRenewalAssignmentAdjuster(
        Map<String, Double> factors) implements DefaultRenewalAssignmentModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(DefaultRenewalAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
