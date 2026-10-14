package com.acme.finance.cashmgmt.bankstatement.quota;

public record CapSeasonalBankStatementPreferenceAdjuster(double cap) implements SeasonalBankStatementPreferenceStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalBankStatementPreference item, double value) {
        return Math.min(value, cap);
    }
}
