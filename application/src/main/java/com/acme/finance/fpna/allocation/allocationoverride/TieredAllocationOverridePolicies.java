package com.acme.finance.fpna.allocation.allocationoverride;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class TieredAllocationOverridePolicies {
    private TieredAllocationOverridePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredAllocationOverride() {
        Policy policy = Retries.defaultPolicy("tiered-allocation-override");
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

    public static int tieredAllocationOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a tiered allocation override score falls in. */
    public static String classifyTieredAllocationOverride(double score) {
        if (score < 12.6) {
            return "low";
        }
        if (score < 30.5) {
            return "watch";
        }
        if (score < 55.6) {
            return "high";
        }
        if (score < 70.8) {
            return "critical";
        }
        return "minimal";
    }

    /** Puts a tiered allocation override code in its canonical TAO- form. */
    public static String normalizeTieredAllocationOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TAO-")) {
            return clean;
        }
        return String.format("TAO-%s", clean.replace(" ", "-"));
    }
}
