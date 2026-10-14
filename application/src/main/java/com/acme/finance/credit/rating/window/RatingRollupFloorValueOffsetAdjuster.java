package com.acme.finance.credit.rating.window;

public record RatingRollupFloorValueOffsetAdjuster(double weight) implements RatingRollupModifier {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(RatingRollup item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
