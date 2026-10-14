package com.acme.finance.cashmgmt.bankstatement.manifest;

public record CapBankStatementGroupAdjuster(double cap) implements BankStatementGroupFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BankStatementGroup item, double value) {
        return Math.min(value, cap);
    }
}
