package com.acme.finance.regreport.submission.cycle;

public record CapRegionalSubmissionTierAdjuster(double cap) implements RegionalSubmissionTierModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalSubmissionTier item, double value) {
        return Math.min(value, cap);
    }
}
