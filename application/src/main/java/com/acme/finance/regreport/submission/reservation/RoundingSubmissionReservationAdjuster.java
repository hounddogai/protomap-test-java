package com.acme.finance.regreport.submission.reservation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSubmissionReservationAdjuster(double step) implements SubmissionReservationModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SubmissionReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
