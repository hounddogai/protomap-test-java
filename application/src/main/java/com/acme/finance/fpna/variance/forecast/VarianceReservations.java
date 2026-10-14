package com.acme.finance.fpna.variance.forecast;

public final class VarianceReservations {
    private VarianceReservations() {}

    /** Starts a variance reservation in status created. */
    public static VarianceReservation newVarianceReservation(String code, String name) {
        return new VarianceReservation(code, name, 0, "", "", VarianceReservationStatus.CREATED);
    }
}
