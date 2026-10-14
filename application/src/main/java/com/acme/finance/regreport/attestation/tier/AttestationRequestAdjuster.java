package com.acme.finance.regreport.attestation.tier;

/** One step of the attestation request calculation. */
public interface AttestationRequestAdjuster {
    String describe();

    double adjust(AttestationRequest item, double value);
}
