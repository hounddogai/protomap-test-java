package com.acme.finance.leasing.renewal.exception;

import java.util.Map;

public record NameBatchedRenewalRuleAdjuster(Map<String, Double> factors) implements BatchedRenewalRuleModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(BatchedRenewalRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
