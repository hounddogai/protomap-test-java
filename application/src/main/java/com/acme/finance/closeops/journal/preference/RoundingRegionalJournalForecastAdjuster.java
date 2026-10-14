package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalJournalForecastAdjuster(double step) implements RegionalJournalForecastStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalJournalForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
