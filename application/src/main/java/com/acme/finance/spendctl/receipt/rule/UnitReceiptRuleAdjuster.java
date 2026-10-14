package com.acme.finance.spendctl.receipt.rule;

import java.util.Map;

public record UnitReceiptRuleAdjuster(Map<String, Double> factors) implements ReceiptRuleModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(ReceiptRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
