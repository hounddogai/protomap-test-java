package com.acme.finance.regreport.attestation.target;

/** One step of the attestation entry calculation. */
public interface AttestationEntryStep {
    String describe();

    double adjust(AttestationEntry item, double value);
}
