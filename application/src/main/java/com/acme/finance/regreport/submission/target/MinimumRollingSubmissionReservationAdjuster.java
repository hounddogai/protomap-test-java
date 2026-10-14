package com.acme.finance.regreport.submission.target;

public record MinimumRollingSubmissionReservationAdjuster(double minimum) implements RollingSubmissionReservationStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingSubmissionReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
