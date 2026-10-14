package com.acme.finance.regreport.attestation.target;

public final class AttestationForecasts {
    private AttestationForecasts() {}

    /** Starts a attestation forecast in status requested. */
    public static AttestationForecast newAttestationForecast(String code, String name) {
        return new AttestationForecast(code, name, 0, "", 0, 0.0, "", "", AttestationForecastStatus.REQUESTED);
    }
}
