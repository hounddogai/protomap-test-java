package com.acme.finance.spendctl.receipt.receiptscore;

public record MinimumFallbackReceiptBudgetAdjuster(double minimum) implements FallbackReceiptBudgetStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackReceiptBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
