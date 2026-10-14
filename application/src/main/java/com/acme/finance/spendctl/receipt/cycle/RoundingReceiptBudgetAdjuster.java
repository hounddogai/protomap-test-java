package com.acme.finance.spendctl.receipt.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReceiptBudgetAdjuster(double step) implements ReceiptBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReceiptBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
