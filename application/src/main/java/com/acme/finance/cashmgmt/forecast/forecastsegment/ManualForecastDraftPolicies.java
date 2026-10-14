package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ManualForecastDraftPolicies {
    private ManualForecastDraftPolicies() {}

    /** Names the band a manual forecast draft score falls in. */
    public static String classifyManualForecastDraft(double score) {
        if (score < 70.4) {
            return "minimal";
        }
        if (score < 98.3) {
            return "high";
        }
        return "critical";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeManualForecastDraft() {
        Policy policy = Retries.defaultPolicy("manual-forecast-draft");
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

    public static int manualForecastDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }
}
