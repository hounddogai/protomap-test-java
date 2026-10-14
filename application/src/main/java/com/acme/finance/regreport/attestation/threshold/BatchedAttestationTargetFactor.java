package com.acme.finance.regreport.attestation.threshold;

/** One step of the batched attestation target calculation. */
public interface BatchedAttestationTargetFactor {
    String describe();

    double adjust(BatchedAttestationTarget item, double value);
}
