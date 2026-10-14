package com.acme.finance.closeops.journal.agreement;

public record PercentJournalDigestAdjuster(double percent) implements JournalDigestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(JournalDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
