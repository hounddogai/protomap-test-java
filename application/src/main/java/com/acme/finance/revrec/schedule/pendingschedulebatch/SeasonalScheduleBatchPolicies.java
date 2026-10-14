package com.acme.finance.revrec.schedule.pendingschedulebatch;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class SeasonalScheduleBatchPolicies {
    private SeasonalScheduleBatchPolicies() {}

    /** Puts a seasonal schedule batch code in its canonical SSB- form. */
    public static String normalizeSeasonalScheduleBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SSB-")) {
            return clean;
        }
        return String.format("SSB-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalScheduleBatch() {
        Policy policy = Retries.defaultPolicy("seasonal-schedule-batch");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static int seasonalScheduleBatchSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a seasonal schedule batch score falls in. */
    public static String classifySeasonalScheduleBatch(double score) {
        if (score < 9.4) {
            return "low";
        }
        if (score < 18.5) {
            return "medium";
        }
        if (score < 37.4) {
            return "watch";
        }
        if (score < 67.9) {
            return "elevated";
        }
        return "critical";
    }
}
