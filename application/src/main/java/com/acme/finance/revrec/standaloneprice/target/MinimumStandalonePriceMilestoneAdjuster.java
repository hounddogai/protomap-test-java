package com.acme.finance.revrec.standaloneprice.target;

public record MinimumStandalonePriceMilestoneAdjuster(double minimum) implements StandalonePriceMilestoneFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StandalonePriceMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
