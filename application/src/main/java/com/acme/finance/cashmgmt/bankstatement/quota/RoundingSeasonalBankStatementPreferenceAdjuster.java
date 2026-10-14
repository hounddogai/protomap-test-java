package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalBankStatementPreferenceAdjuster(
        double step) implements SeasonalBankStatementPreferenceStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalBankStatementPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
