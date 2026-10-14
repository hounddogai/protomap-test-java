package com.acme.finance.cashmgmt.bankstatement.digest;

public record PercentBankStatementTargetAdjuster(double percent) implements BankStatementTargetAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BankStatementTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
