package com.acme.finance.revrec.contract.score;

public final class LenientContractReservations {
    private LenientContractReservations() {}

    /** Starts a lenient contract reservation in status proposed. */
    public static LenientContractReservation newLenientContractReservation(String code, String name) {
        return new LenientContractReservation(
                code,
                name,
                0,
                0.0,
                0.0,
                0,
                "",
                0,
                LenientContractReservationStatus.PROPOSED);
    }
}
