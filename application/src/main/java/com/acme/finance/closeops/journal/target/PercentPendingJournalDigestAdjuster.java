package com.acme.finance.closeops.journal.target;

public record PercentPendingJournalDigestAdjuster(double percent) implements PendingJournalDigestStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingJournalDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
