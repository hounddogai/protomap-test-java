package com.acme.finance.regreport.attestation.metric;

/** One step of the attestation score calculation. */
public interface AttestationScoreAdjuster {
    String describe();

    double adjust(AttestationScore item, double value);
}
