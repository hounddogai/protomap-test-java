package com.acme.finance.revrec.performanceobligation.obligationledger;

public record CapPerformanceObligationReservationAdjuster(
        double cap) implements PerformanceObligationReservationAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PerformanceObligationReservation item, double value) {
        return Math.min(value, cap);
    }
}
