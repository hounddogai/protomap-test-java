package com.acme.finance.cashmgmt.bankstatement.quota;

public record MinimumSeasonalBankStatementPreferenceAdjuster(
        double minimum) implements SeasonalBankStatementPreferenceStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalBankStatementPreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
