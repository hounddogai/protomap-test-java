package com.acme.finance.cashmgmt.bankstatement.variance;

public record CapBankStatementVarianceAdjuster(double cap) implements BankStatementVarianceStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BankStatementVariance item, double value) {
        return Math.min(value, cap);
    }
}
