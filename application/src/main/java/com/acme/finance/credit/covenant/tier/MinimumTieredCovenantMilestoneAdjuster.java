package com.acme.finance.credit.covenant.tier;

public record MinimumTieredCovenantMilestoneAdjuster(double minimum) implements TieredCovenantMilestoneFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredCovenantMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
