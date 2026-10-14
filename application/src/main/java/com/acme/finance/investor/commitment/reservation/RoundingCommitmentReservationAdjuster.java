package com.acme.finance.investor.commitment.reservation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCommitmentReservationAdjuster(double step) implements CommitmentReservationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CommitmentReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
