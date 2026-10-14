package com.acme.finance.cashmgmt.bankstatement.batch;

public record MinimumBankStatementBatchAdjuster(double minimum) implements BankStatementBatchModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BankStatementBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
