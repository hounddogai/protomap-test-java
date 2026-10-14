package com.acme.finance.regreport.filing.score;

import java.util.Map;

public record LabelFilingAssignmentAdjuster(Map<String, Double> factors) implements FilingAssignmentAdjuster {
    @Override
    public String describe() {
        return "by label";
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
