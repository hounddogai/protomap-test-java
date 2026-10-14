package com.acme.finance.regreport.attestation.attestationclaim;

/** One step of the manual attestation segment calculation. */
public interface ManualAttestationSegmentStep {
    String describe();

    double adjust(ManualAttestationSegment item, double value);
}
