package com.acme.finance.cashmgmt.bankstatement.snapshot;

public record CapBankStatementExceptionAdjuster(double cap) implements BankStatementExceptionFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BankStatementException item, double value) {
        return Math.min(value, cap);
    }
}
