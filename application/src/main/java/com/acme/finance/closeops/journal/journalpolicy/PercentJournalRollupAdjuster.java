package com.acme.finance.closeops.journal.journalpolicy;

public record PercentJournalRollupAdjuster(double percent) implements JournalRollupModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(JournalRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
