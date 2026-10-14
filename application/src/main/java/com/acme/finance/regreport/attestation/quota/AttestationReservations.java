package com.acme.finance.regreport.attestation.quota;

public final class AttestationReservations {
    private AttestationReservations() {}

    /** Starts a attestation reservation in status draft. */
    public static AttestationReservation newAttestationReservation(String code, String title) {
        return new AttestationReservation(
                code,
                title,
                0.0,
                0,
                0,
                "",
                0.0,
                0,
                false,
                AttestationReservationStatus.DRAFT);
    }
}
