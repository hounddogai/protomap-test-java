package com.acme.finance.revrec.performanceobligation.obligationsegment;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class LegacyPerformanceObligationSegmentPolicies {
    private LegacyPerformanceObligationSegmentPolicies() {}

    public static int legacyPerformanceObligationSegmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a legacy performance obligation segment code in its canonical LPOS- form. */
    public static String normalizeLegacyPerformanceObligationSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LPOS-")) {
            return clean;
        }
        return String.format("LPOS-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLegacyPerformanceObligationSegment() {
        Policy policy = Retries.defaultPolicy("legacy-performance-obligation-segment");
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
}
