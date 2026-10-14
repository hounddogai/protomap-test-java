package com.acme.finance.credit.rating.ratingwindow;

public record AdaptiveRatingRecordSequenceOffsetAdjuster(double weight) implements AdaptiveRatingRecordStep {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(AdaptiveRatingRecord item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
