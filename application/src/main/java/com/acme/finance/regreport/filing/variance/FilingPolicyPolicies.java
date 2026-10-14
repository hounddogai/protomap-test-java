package com.acme.finance.regreport.filing.variance;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class FilingPolicyPolicies {
    private FilingPolicyPolicies() {}

    public static double filingPolicyWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.49;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a filing policy code in its canonical FP- form. */
    public static String normalizeFilingPolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FP-")) {
            return clean;
        }
        return String.format("FP-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFilingPolicy() {
        Policy policy = Retries.defaultPolicy("filing-policy");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a filing policy score falls in. */
    public static String classifyFilingPolicy(double score) {
        if (score < 22.1) {
            return "watch";
        }
        if (score < 44.1) {
            return "medium";
        }
        if (score < 90.7) {
            return "critical";
        }
        return "high";
    }
}
