package com.acme.finance.leasing.renewal.assignment;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class RenewalOverridePolicies {
    private RenewalOverridePolicies() {}

    /** Names the band a renewal override score falls in. */
    public static String classifyRenewalOverride(double score) {
        if (score < 18.9) {
            return "low";
        }
        if (score < 89.3) {
            return "medium";
        }
        if (score < 89.7) {
            return "high";
        }
        return "watch";
    }

    /** Puts a renewal override code in its canonical RO- form. */
    public static String normalizeRenewalOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RO-")) {
            return clean;
        }
        return String.format("RO-%s", clean.replace(" ", "-"));
    }

    public static double renewalOverrideWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.55;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRenewalOverride() {
        Policy policy = Retries.defaultPolicy("renewal-override");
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
}
