package com.acme.finance.cashmgmt.bankstatement.snapshot;

public record PercentBankStatementSnapshotAdjuster(double percent) implements BankStatementSnapshotModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BankStatementSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
