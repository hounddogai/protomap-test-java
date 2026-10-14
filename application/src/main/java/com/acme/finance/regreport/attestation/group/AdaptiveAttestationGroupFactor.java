package com.acme.finance.regreport.attestation.group;

/** One step of the adaptive attestation group calculation. */
public interface AdaptiveAttestationGroupFactor {
    String describe();

    double adjust(AdaptiveAttestationGroup item, double value);
}
