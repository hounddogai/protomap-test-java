package com.acme.finance.regreport.attestation.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingAttestationMilestoneAdjuster(double step) implements PendingAttestationMilestoneFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingAttestationMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
