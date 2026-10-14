package com.acme.finance.regreport.attestation.window;

/** One step of the attestation policy calculation. */
public interface AttestationPolicyAdjuster {
    String describe();

    double adjust(AttestationPolicy item, double value);
}
