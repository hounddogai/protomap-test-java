package com.acme.finance.closeops.journal.target;

public record PercentJournalTargetAdjuster(double percent) implements JournalTargetAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(JournalTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
