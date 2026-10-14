package com.acme.finance.leasing.amortization.reservation;

import java.util.HashMap;

public final class WeightedAmortizationReservations {
    private WeightedAmortizationReservations() {}

    /** Starts a weighted amortization reservation in status idle. */
    public static WeightedAmortizationReservation newWeightedAmortizationReservation(String code, String title) {
        return new WeightedAmortizationReservation(
                code,
                title,
                0,
                0,
                0,
                0,
                "",
                new HashMap<>(),
                WeightedAmortizationReservationStatus.IDLE);
    }
}
