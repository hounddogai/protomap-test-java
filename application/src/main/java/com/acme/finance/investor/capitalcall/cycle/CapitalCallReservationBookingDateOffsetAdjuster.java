package com.acme.finance.investor.capitalcall.cycle;

public record CapitalCallReservationBookingDateOffsetAdjuster(double weight) implements CapitalCallReservationAdjuster {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(CapitalCallReservation item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
