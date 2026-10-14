package com.acme.finance.cashmgmt.bankstatement.quota;

import java.util.List;

public record TieredSeasonalBankStatementPreferenceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalBankStatementPreferenceStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalBankStatementPreference item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
