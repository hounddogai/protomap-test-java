package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class TieredPerformanceObligationSegmentPolicies {
    private TieredPerformanceObligationSegmentPolicies() {}

    /** Names the band a tiered performance obligation segment score falls in. */
    public static String classifyTieredPerformanceObligationSegment(double score) {
        if (score < 35.6) {
            return "medium";
        }
        if (score < 40.5) {
            return "high";
        }
        if (score < 59.5) {
            return "elevated";
        }
        return "watch";
    }

    /** Puts a tiered performance obligation segment code in its canonical TPOS- form. */
    public static String normalizeTieredPerformanceObligationSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TPOS-")) {
            return clean;
        }
        return String.format("TPOS-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredPerformanceObligationSegment() {
        Policy policy = Retries.defaultPolicy("tiered-performance-obligation-segment");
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

    public static String tieredPerformanceObligationSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
