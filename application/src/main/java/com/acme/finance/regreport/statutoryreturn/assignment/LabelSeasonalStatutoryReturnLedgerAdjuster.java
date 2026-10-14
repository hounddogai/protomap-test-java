package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.Map;

public record LabelSeasonalStatutoryReturnLedgerAdjuster(
        Map<String, Double> factors) implements SeasonalStatutoryReturnLedgerStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(SeasonalStatutoryReturnLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
