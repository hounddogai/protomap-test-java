package com.acme.finance.fpna.variance.forecast;

public record VarianceItemWindowDaysOffsetAdjuster(double weight) implements VarianceItemFactor {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(VarianceItem item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
