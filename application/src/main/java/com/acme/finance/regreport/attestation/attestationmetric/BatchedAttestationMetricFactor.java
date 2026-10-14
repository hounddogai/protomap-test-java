package com.acme.finance.regreport.attestation.attestationmetric;

/** One step of the batched attestation metric calculation. */
public interface BatchedAttestationMetricFactor {
    String describe();

    double adjust(BatchedAttestationMetric item, double value);
}
