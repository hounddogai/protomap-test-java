package com.acme.finance.credit.covenant.tier;

public record CapTieredCovenantMilestoneAdjuster(double cap) implements TieredCovenantMilestoneFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredCovenantMilestone item, double value) {
        return Math.min(value, cap);
    }
}
