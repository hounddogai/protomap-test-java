package com.acme.finance.investor.commitment.reservation;

import java.util.Map;

public record TitleCommitmentReservationAdjuster(Map<String, Double> factors) implements CommitmentReservationAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(CommitmentReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
