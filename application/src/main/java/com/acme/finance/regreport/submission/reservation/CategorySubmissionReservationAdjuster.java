package com.acme.finance.regreport.submission.reservation;

import java.util.Map;

public record CategorySubmissionReservationAdjuster(
        Map<String, Double> factors) implements SubmissionReservationModifier {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(SubmissionReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
