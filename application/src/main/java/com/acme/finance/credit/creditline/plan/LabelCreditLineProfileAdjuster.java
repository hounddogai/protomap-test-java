package com.acme.finance.credit.creditline.plan;

import java.util.Map;

public record LabelCreditLineProfileAdjuster(Map<String, Double> factors) implements CreditLineProfileFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(CreditLineProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
