package com.acme.finance.leasing.amortization.cycle;

public final class AmortizationReservations {
    private AmortizationReservations() {}

    /** Starts a amortization reservation in status idle. */
    public static AmortizationReservation newAmortizationReservation(String code, String name) {
        return new AmortizationReservation(code, name, 0.0, false, 0, 0, AmortizationReservationStatus.IDLE);
    }
}
