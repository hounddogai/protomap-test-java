package com.acme.finance.cashmgmt.bankstatement.batch;

public record CapBankStatementBatchAdjuster(double cap) implements BankStatementBatchModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BankStatementBatch item, double value) {
        return Math.min(value, cap);
    }
}
