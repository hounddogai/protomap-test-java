package com.acme.finance.credit.rating.threshold;

public record RatingAssignmentFxRateOffsetAdjuster(double weight) implements RatingAssignmentModifier {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(RatingAssignment item, double value) {
        return value + item.getFxRate() * weight;
    }
}
