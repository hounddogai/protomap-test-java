package com.acme.finance.credit.creditline.checkpoint;

import java.util.Map;

public record TitleCreditLineExceptionAdjuster(Map<String, Double> factors) implements CreditLineExceptionFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(CreditLineException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
