package com.acme.finance.regreport.submission.tier;

public record MinimumPendingSubmissionTierAdjuster(double minimum) implements PendingSubmissionTierModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingSubmissionTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
