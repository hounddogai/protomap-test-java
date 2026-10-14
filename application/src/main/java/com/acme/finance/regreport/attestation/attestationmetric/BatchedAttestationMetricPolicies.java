package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.numbers.Numbers;

public final class BatchedAttestationMetricPolicies {
    private BatchedAttestationMetricPolicies() {}

    public static double batchedAttestationMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.22;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int batchedAttestationMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    public static String batchedAttestationMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a batched attestation metric score falls in. */
    public static String classifyBatchedAttestationMetric(double score) {
        if (score < 42.0) {
            return "minimal";
        }
        if (score < 95.5) {
            return "critical";
        }
        return "watch";
    }
}
