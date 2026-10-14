package com.acme.finance.leasing.amortization.cycle;

public record CapCappedAmortizationReservationAdjuster(double cap) implements CappedAmortizationReservationStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedAmortizationReservation item, double value) {
        return Math.min(value, cap);
    }
}
