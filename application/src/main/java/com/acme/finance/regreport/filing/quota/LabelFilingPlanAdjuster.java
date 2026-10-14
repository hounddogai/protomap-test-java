package com.acme.finance.regreport.filing.quota;

import java.util.Map;

public record LabelFilingPlanAdjuster(Map<String, Double> factors) implements FilingPlanFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(FilingPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
