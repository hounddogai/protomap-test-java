package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class GlobalPoolAssignmentPolicies {
    private GlobalPoolAssignmentPolicies() {}

    /** Names the band a global pool assignment score falls in. */
    public static String classifyGlobalPoolAssignment(double score) {
        if (score < 28.7) {
            return "high";
        }
        if (score < 30.4) {
            return "watch";
        }
        if (score < 74.1) {
            return "minimal";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalPoolAssignment() {
        Policy policy = Retries.defaultPolicy("global-pool-assignment");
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

    /** Puts a global pool assignment code in its canonical GPA- form. */
    public static String normalizeGlobalPoolAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GPA-")) {
            return clean;
        }
        return String.format("GPA-%s", clean.replace(" ", "-"));
    }
}
