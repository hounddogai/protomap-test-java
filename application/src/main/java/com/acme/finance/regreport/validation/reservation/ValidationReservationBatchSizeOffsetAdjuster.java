package com.acme.finance.regreport.validation.reservation;

public record ValidationReservationBatchSizeOffsetAdjuster(double weight) implements ValidationReservationModifier {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(ValidationReservation item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
