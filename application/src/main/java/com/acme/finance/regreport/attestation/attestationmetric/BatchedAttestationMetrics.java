package com.acme.finance.regreport.attestation.attestationmetric;

public final class BatchedAttestationMetrics {
    private BatchedAttestationMetrics() {}

    /** Starts a batched attestation metric in status new. */
    public static BatchedAttestationMetric newBatchedAttestationMetric(String code, String label) {
        return new BatchedAttestationMetric(
                code,
                label,
                0,
                "",
                0.0,
                "",
                "",
                0.0,
                0.0,
                "",
                BatchedAttestationMetricStatus.NEW);
    }
}
