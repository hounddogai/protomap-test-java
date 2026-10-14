package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBankStatementSnapshotAdjuster(double step) implements BankStatementSnapshotModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BankStatementSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
