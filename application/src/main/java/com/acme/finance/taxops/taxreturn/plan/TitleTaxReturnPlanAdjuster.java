package com.acme.finance.taxops.taxreturn.plan;

import java.util.Map;

public record TitleTaxReturnPlanAdjuster(Map<String, Double> factors) implements TaxReturnPlanFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(TaxReturnPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
