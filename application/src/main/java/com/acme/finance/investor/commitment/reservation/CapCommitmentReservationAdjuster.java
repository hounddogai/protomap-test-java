package com.acme.finance.investor.commitment.reservation;

public record CapCommitmentReservationAdjuster(double cap) implements CommitmentReservationAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CommitmentReservation item, double value) {
        return Math.min(value, cap);
    }
}
