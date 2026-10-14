package com.acme.finance.regreport.submission.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingSubmissionReservationAdjuster(double step) implements RollingSubmissionReservationStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingSubmissionReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
