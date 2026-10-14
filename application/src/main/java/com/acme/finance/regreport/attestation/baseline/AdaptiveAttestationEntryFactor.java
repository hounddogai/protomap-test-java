package com.acme.finance.regreport.attestation.baseline;

/** One step of the adaptive attestation entry calculation. */
public interface AdaptiveAttestationEntryFactor {
    String describe();

    double adjust(AdaptiveAttestationEntry item, double value);
}
