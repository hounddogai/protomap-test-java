package com.acme.finance.spendctl.receipt.cycle;

public record MinimumReceiptBudgetAdjuster(double minimum) implements ReceiptBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReceiptBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
