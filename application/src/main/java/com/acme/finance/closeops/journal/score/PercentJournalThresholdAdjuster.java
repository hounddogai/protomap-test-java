package com.acme.finance.closeops.journal.score;

public record PercentJournalThresholdAdjuster(double percent) implements JournalThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(JournalThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
