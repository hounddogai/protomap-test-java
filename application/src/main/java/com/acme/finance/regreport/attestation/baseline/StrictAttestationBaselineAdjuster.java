package com.acme.finance.regreport.attestation.baseline;

/** One step of the strict attestation baseline calculation. */
public interface StrictAttestationBaselineAdjuster {
    String describe();

    double adjust(StrictAttestationBaseline item, double value);
}
