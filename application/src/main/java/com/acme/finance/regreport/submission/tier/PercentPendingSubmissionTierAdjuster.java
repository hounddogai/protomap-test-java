package com.acme.finance.regreport.submission.tier;

public record PercentPendingSubmissionTierAdjuster(double percent) implements PendingSubmissionTierModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingSubmissionTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
