package com.acme.finance.credit.covenant.tier;

public record PercentTieredCovenantMilestoneAdjuster(double percent) implements TieredCovenantMilestoneFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredCovenantMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
