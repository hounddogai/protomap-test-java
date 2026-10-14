package com.acme.finance.closeops.journal.threshold;

public record PercentJournalNoticeAdjuster(double percent) implements JournalNoticeStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(JournalNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
