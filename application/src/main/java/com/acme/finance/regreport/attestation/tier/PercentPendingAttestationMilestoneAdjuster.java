package com.acme.finance.regreport.attestation.tier;

public record PercentPendingAttestationMilestoneAdjuster(double percent) implements PendingAttestationMilestoneFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingAttestationMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
