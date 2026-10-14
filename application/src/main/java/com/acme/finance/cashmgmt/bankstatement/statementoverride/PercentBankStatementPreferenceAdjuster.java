package com.acme.finance.cashmgmt.bankstatement.statementoverride;

public record PercentBankStatementPreferenceAdjuster(double percent) implements BankStatementPreferenceStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BankStatementPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
