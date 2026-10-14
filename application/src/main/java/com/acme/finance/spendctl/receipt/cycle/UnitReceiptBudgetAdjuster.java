package com.acme.finance.spendctl.receipt.cycle;

import java.util.Map;

public record UnitReceiptBudgetAdjuster(Map<String, Double> factors) implements ReceiptBudgetAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(ReceiptBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
