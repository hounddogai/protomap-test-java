package com.acme.finance.regreport.filing.reservation;

public record PendingFilingReservationDiscountOffsetAdjuster(
        double weight) implements PendingFilingReservationAdjuster {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(PendingFilingReservation item, double value) {
        return value + item.getDiscount() * weight;
    }
}
