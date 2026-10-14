package com.acme.finance.regreport.attestation.metric;

public final class AttestationMetrics {
    private AttestationMetrics() {}

    /** Starts a attestation metric in status created. */
    public static AttestationMetric newAttestationMetric(String code, String label) {
        return new AttestationMetric(code, label, "", 0, "", 0.0, "", 0.0, 0, AttestationMetricStatus.CREATED);
    }
}
