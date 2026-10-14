package com.acme.finance.spendctl.receipt.receiptscore;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackReceiptBudgetAdjuster(double step) implements FallbackReceiptBudgetStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackReceiptBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
