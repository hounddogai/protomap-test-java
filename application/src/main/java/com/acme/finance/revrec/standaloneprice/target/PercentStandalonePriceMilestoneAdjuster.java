package com.acme.finance.revrec.standaloneprice.target;

public record PercentStandalonePriceMilestoneAdjuster(double percent) implements StandalonePriceMilestoneFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StandalonePriceMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
