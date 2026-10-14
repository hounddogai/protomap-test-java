package com.acme.finance.regreport.attestation.preference;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class AttestationSummaryPolicies {
    private AttestationSummaryPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAttestationSummary() {
        Policy policy = Retries.defaultPolicy("attestation-summary");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static double attestationSummaryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.6;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a attestation summary score falls in. */
    public static String classifyAttestationSummary(double score) {
        if (score < 63.3) {
            return "medium";
        }
        if (score < 80.5) {
            return "minimal";
        }
        if (score < 95.1) {
            return "low";
        }
        return "watch";
    }

    /** Puts a attestation summary code in its canonical AS- form. */
    public static String normalizeAttestationSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AS-")) {
            return clean;
        }
        return String.format("AS-%s", clean.replace(" ", "-"));
    }
}
