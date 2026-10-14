package com.acme.finance.spendctl.receipt.cycle;

public record PercentReceiptBudgetAdjuster(double percent) implements ReceiptBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReceiptBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
