package com.acme.finance.investor.commitment.reservation;

import java.util.List;

public record TieredCommitmentReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CommitmentReservationAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CommitmentReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
