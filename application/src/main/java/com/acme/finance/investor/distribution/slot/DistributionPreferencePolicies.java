package com.acme.finance.investor.distribution.slot;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class DistributionPreferencePolicies {
    private DistributionPreferencePolicies() {}

    /** Puts a distribution preference code in its canonical DP- form. */
    public static String normalizeDistributionPreferenceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DP-")) {
            return clean;
        }
        return String.format("DP-%s", clean.replace(" ", "-"));
    }

    /** Names the band a distribution preference score falls in. */
    public static String classifyDistributionPreference(double score) {
        if (score < 44.9) {
            return "elevated";
        }
        if (score < 93.0) {
            return "low";
        }
        return "minimal";
    }

    public static double distributionPreferenceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.79;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDistributionPreference() {
        Policy policy = Retries.defaultPolicy("distribution-preference");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
