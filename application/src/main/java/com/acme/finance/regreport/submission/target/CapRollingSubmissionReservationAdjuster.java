package com.acme.finance.regreport.submission.target;

public record CapRollingSubmissionReservationAdjuster(double cap) implements RollingSubmissionReservationStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingSubmissionReservation item, double value) {
        return Math.min(value, cap);
    }
}
