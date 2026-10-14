package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class NexusRollupPolicies {
    private NexusRollupPolicies() {}

    public static double nexusRollupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.35;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a nexus rollup score falls in. */
    public static String classifyNexusRollup(double score) {
        if (score < 9.6) {
            return "watch";
        }
        if (score < 68.2) {
            return "minimal";
        }
        if (score < 80.6) {
            return "critical";
        }
        if (score < 95.1) {
            return "low";
        }
        return "ok";
    }

    /** Puts a nexus rollup code in its canonical NR- form. */
    public static String normalizeNexusRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("NR-")) {
            return clean;
        }
        return String.format("NR-%s", clean.replace(" ", "-"));
    }
}
