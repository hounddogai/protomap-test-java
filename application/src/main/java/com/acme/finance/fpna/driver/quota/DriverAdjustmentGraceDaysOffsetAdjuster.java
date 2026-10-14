package com.acme.finance.fpna.driver.quota;

public record DriverAdjustmentGraceDaysOffsetAdjuster(double weight) implements DriverAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(DriverAdjustment item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
