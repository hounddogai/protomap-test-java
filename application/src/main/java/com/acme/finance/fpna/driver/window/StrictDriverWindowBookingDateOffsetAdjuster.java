package com.acme.finance.fpna.driver.window;

public record StrictDriverWindowBookingDateOffsetAdjuster(double weight) implements StrictDriverWindowFactor {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(StrictDriverWindow item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
