package com.acme.finance.cashmgmt.bankstatement.snapshot;

public record MinimumBankStatementSnapshotAdjuster(double minimum) implements BankStatementSnapshotModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BankStatementSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
