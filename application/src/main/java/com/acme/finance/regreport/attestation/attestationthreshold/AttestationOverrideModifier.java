package com.acme.finance.regreport.attestation.attestationthreshold;

/** One step of the attestation override calculation. */
public interface AttestationOverrideModifier {
    String describe();

    double adjust(AttestationOverride item, double value);
}
