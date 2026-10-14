package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class AttestationThresholdPolicies {
    private AttestationThresholdPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAttestationThreshold() {
        Policy policy = Retries.defaultPolicy("attestation-threshold");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Puts a attestation threshold code in its canonical AT- form. */
    public static String normalizeAttestationThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AT-")) {
            return clean;
        }
        return String.format("AT-%s", clean.replace(" ", "-"));
    }

    public static double attestationThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.43;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int attestationThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }
}
