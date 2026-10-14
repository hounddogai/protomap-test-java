package com.acme.finance.leasing.amortization.reservation;

public record WeightedAmortizationReservationLimitOffsetAdjuster(
        double weight) implements WeightedAmortizationReservationAdjuster {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(WeightedAmortizationReservation item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
