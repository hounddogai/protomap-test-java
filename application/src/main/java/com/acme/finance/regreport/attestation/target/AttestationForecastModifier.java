package com.acme.finance.regreport.attestation.target;

/** One step of the attestation forecast calculation. */
public interface AttestationForecastModifier {
    String describe();

    double adjust(AttestationForecast item, double value);
}
