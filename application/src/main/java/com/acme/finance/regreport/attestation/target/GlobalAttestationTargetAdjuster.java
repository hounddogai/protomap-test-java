package com.acme.finance.regreport.attestation.target;

/** One step of the global attestation target calculation. */
public interface GlobalAttestationTargetAdjuster {
    String describe();

    double adjust(GlobalAttestationTarget item, double value);
}
