package com.acme.finance.cashmgmt.bankstatement.digest;

public record CapBankStatementTargetAdjuster(double cap) implements BankStatementTargetAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BankStatementTarget item, double value) {
        return Math.min(value, cap);
    }
}
