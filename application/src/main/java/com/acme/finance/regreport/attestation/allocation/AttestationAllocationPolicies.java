package com.acme.finance.regreport.attestation.allocation;

public final class AttestationAllocationPolicies {
    private AttestationAllocationPolicies() {}

    /** Names the band a attestation allocation score falls in. */
    public static String classifyAttestationAllocation(double score) {
        if (score < 33.9) {
            return "critical";
        }
        if (score < 86.6) {
            return "ok";
        }
        return "elevated";
    }

    public static int attestationAllocationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
