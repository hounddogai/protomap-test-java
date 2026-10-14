package com.acme.finance.credit.creditline.group;

import java.util.Map;

public record UnitCreditLineVarianceAdjuster(Map<String, Double> factors) implements CreditLineVarianceAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(CreditLineVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
