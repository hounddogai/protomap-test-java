package com.acme.finance.revrec.contract.assignment;

public final class AdaptiveContractReservations {
    private AdaptiveContractReservations() {}

    /** Starts a adaptive contract reservation in status created. */
    public static AdaptiveContractReservation newAdaptiveContractReservation(String code, String label) {
        return new AdaptiveContractReservation(code, label, "", 0.0, 0, 0, AdaptiveContractReservationStatus.CREATED);
    }
}
