package com.acme.finance.investor.commitment.reservation;

public record CommitmentReservationDiscountOffsetAdjuster(double weight) implements CommitmentReservationAdjuster {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(CommitmentReservation item, double value) {
        return value + item.getDiscount() * weight;
    }
}
