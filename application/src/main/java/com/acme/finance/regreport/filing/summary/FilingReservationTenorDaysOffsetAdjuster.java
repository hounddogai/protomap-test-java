package com.acme.finance.regreport.filing.summary;

public record FilingReservationTenorDaysOffsetAdjuster(double weight) implements FilingReservationFactor {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(FilingReservation item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
