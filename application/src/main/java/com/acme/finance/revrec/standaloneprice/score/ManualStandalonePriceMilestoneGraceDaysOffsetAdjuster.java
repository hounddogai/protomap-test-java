package com.acme.finance.revrec.standaloneprice.score;

public record ManualStandalonePriceMilestoneGraceDaysOffsetAdjuster(
        double weight) implements ManualStandalonePriceMilestoneFactor {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(ManualStandalonePriceMilestone item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
