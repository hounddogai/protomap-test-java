package com.acme.finance.cashmgmt.bankstatement.recorditem;

public record CapBankStatementRecordAdjuster(double cap) implements BankStatementRecordModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BankStatementRecord item, double value) {
        return Math.min(value, cap);
    }
}
