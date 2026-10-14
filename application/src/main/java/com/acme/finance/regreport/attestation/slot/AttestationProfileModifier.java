package com.acme.finance.regreport.attestation.slot;

/** One step of the attestation profile calculation. */
public interface AttestationProfileModifier {
    String describe();

    double adjust(AttestationProfile item, double value);
}
