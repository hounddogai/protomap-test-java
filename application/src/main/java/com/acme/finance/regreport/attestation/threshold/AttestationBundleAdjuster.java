package com.acme.finance.regreport.attestation.threshold;

/** One step of the attestation bundle calculation. */
public interface AttestationBundleAdjuster {
    String describe();

    double adjust(AttestationBundle item, double value);
}
