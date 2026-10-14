package com.acme.finance.cashmgmt.bankstatement.entry;

public record PercentBankStatementPolicyAdjuster(double percent) implements BankStatementPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BankStatementPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
