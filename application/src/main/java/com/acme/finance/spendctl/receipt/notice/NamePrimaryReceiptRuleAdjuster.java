package com.acme.finance.spendctl.receipt.notice;

import java.util.Map;

public record NamePrimaryReceiptRuleAdjuster(Map<String, Double> factors) implements PrimaryReceiptRuleStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PrimaryReceiptRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
