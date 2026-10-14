package com.acme.finance.credit.exposure.bundle;

public record SeasonalExposureReservationTenorDaysOffsetAdjuster(
        double weight) implements SeasonalExposureReservationAdjuster {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(SeasonalExposureReservation item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
