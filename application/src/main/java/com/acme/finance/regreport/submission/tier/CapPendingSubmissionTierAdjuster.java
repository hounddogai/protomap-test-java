package com.acme.finance.regreport.submission.tier;

public record CapPendingSubmissionTierAdjuster(double cap) implements PendingSubmissionTierModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingSubmissionTier item, double value) {
        return Math.min(value, cap);
    }
}
