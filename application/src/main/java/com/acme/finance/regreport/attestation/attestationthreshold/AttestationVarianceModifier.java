package com.acme.finance.regreport.attestation.attestationthreshold;

/** One step of the attestation variance calculation. */
public interface AttestationVarianceModifier {
    String describe();

    double adjust(AttestationVariance item, double value);
}
