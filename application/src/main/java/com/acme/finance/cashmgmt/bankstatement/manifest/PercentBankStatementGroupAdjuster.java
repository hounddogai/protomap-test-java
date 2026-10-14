package com.acme.finance.cashmgmt.bankstatement.manifest;

public record PercentBankStatementGroupAdjuster(double percent) implements BankStatementGroupFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BankStatementGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
