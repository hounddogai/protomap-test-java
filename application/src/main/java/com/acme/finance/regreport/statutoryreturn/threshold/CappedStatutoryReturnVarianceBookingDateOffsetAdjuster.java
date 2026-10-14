package com.acme.finance.regreport.statutoryreturn.threshold;

public record CappedStatutoryReturnVarianceBookingDateOffsetAdjuster(
        double weight) implements CappedStatutoryReturnVarianceStep {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(CappedStatutoryReturnVariance item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
