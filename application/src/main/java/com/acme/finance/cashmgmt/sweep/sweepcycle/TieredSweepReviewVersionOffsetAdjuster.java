package com.acme.finance.cashmgmt.sweep.sweepcycle;

public record TieredSweepReviewVersionOffsetAdjuster(double weight) implements TieredSweepReviewModifier {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(TieredSweepReview item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
