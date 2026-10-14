package com.acme.finance.closeops.periodclose.digest;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PeriodCloseSegmentPolicies {
    private PeriodCloseSegmentPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePeriodCloseSegment() {
        Policy policy = Retries.defaultPolicy("period-close-segment");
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

    /** Puts a period close segment code in its canonical PCS- form. */
    public static String normalizePeriodCloseSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCS-")) {
            return clean;
        }
        return String.format("PCS-%s", clean.replace(" ", "-"));
    }

    /** Names the band a period close segment score falls in. */
    public static String classifyPeriodCloseSegment(double score) {
        if (score < 86.6) {
            return "watch";
        }
        if (score < 87.8) {
            return "elevated";
        }
        if (score < 92.6) {
            return "medium";
        }
        return "high";
    }
}
