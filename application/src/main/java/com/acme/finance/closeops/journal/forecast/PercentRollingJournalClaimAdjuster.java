package com.acme.finance.closeops.journal.forecast;

public record PercentRollingJournalClaimAdjuster(double percent) implements RollingJournalClaimFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingJournalClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
