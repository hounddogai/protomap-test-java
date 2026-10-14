package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class WeightedForecastSegmentPolicies {
    private WeightedForecastSegmentPolicies() {}

    /** Puts a weighted forecast segment code in its canonical WFS- form. */
    public static String normalizeWeightedForecastSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WFS-")) {
            return clean;
        }
        return String.format("WFS-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedForecastSegment() {
        Policy policy = Retries.defaultPolicy("weighted-forecast-segment");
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

    public static int weightedForecastSegmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
