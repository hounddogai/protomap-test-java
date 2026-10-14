package com.acme.finance.regreport.attestation.tier;

import java.util.List;

public record TieredPendingAttestationMilestoneAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PendingAttestationMilestoneFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PendingAttestationMilestone item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
