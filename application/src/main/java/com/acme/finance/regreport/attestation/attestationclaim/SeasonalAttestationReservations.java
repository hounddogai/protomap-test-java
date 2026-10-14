package com.acme.finance.regreport.attestation.attestationclaim;

public final class SeasonalAttestationReservations {
    private SeasonalAttestationReservations() {}

    /** Starts a seasonal attestation reservation in status planned. */
    public static SeasonalAttestationReservation newSeasonalAttestationReservation(String code, String name) {
        return new SeasonalAttestationReservation(
                code,
                name,
                0,
                0.0,
                "",
                0.0,
                0,
                0.0,
                0,
                0.0,
                SeasonalAttestationReservationStatus.PLANNED);
    }
}
