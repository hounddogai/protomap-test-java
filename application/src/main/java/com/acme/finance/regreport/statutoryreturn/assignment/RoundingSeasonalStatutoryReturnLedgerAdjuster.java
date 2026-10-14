package com.acme.finance.regreport.statutoryreturn.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalStatutoryReturnLedgerAdjuster(double step) implements SeasonalStatutoryReturnLedgerStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalStatutoryReturnLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
