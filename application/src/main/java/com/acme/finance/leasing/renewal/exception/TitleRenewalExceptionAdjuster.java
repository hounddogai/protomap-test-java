package com.acme.finance.leasing.renewal.exception;

import java.util.Map;

public record TitleRenewalExceptionAdjuster(Map<String, Double> factors) implements RenewalExceptionStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(RenewalException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
