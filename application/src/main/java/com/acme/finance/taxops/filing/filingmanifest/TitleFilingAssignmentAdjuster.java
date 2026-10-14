package com.acme.finance.taxops.filing.filingmanifest;

import java.util.Map;

public record TitleFilingAssignmentAdjuster(Map<String, Double> factors) implements FilingAssignmentAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(FilingAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
