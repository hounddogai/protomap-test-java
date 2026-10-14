package com.acme.finance.cashmgmt.bankstatement.entry;

public record CapBankStatementScoreAdjuster(double cap) implements BankStatementScoreModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BankStatementScore item, double value) {
        return Math.min(value, cap);
    }
}
