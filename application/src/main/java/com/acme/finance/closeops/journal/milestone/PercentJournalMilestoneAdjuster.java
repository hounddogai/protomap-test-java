package com.acme.finance.closeops.journal.milestone;

public record PercentJournalMilestoneAdjuster(double percent) implements JournalMilestoneFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(JournalMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
