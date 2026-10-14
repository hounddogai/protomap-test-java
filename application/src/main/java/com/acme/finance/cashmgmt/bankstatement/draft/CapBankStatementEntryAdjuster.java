package com.acme.finance.cashmgmt.bankstatement.draft;

public record CapBankStatementEntryAdjuster(double cap) implements BankStatementEntryAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BankStatementEntry item, double value) {
        return Math.min(value, cap);
    }
}
