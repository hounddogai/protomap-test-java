package com.acme.finance.regreport.attestation.claim;

/** One step of the attestation segment calculation. */
public interface AttestationSegmentFactor {
    String describe();

    double adjust(AttestationSegment item, double value);
}
