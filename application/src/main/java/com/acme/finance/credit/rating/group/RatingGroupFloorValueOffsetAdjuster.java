package com.acme.finance.credit.rating.group;

public record RatingGroupFloorValueOffsetAdjuster(double weight) implements RatingGroupFactor {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(RatingGroup item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
