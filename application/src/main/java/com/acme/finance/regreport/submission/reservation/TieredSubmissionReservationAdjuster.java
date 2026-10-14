package com.acme.finance.regreport.submission.reservation;

import java.util.List;

public record TieredSubmissionReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SubmissionReservationModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SubmissionReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
