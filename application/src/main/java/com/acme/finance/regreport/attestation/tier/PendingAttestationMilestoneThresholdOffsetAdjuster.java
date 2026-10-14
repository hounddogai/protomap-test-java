package com.acme.finance.regreport.attestation.tier;

public record PendingAttestationMilestoneThresholdOffsetAdjuster(
        double weight) implements PendingAttestationMilestoneFactor {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(PendingAttestationMilestone item, double value) {
        return value + item.getThreshold() * weight;
    }
}
