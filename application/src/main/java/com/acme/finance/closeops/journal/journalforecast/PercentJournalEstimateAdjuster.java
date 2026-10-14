package com.acme.finance.closeops.journal.journalforecast;

public record PercentJournalEstimateAdjuster(double percent) implements JournalEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(JournalEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
