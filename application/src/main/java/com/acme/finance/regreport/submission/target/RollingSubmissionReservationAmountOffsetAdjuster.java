package com.acme.finance.regreport.submission.target;

public record RollingSubmissionReservationAmountOffsetAdjuster(
        double weight) implements RollingSubmissionReservationStep {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(RollingSubmissionReservation item, double value) {
        return value + item.getAmount() * weight;
    }
}
