package com.acme.finance.fpna.driver.milestone;

public record GlobalDriverRecordMaximumOffsetAdjuster(double weight) implements GlobalDriverRecordFactor {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(GlobalDriverRecord item, double value) {
        return value + item.getMaximum() * weight;
    }
}
