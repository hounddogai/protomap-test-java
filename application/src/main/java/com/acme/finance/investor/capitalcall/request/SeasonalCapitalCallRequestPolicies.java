package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class SeasonalCapitalCallRequestPolicies {
    private SeasonalCapitalCallRequestPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalCapitalCallRequest() {
        Policy policy = Retries.defaultPolicy("seasonal-capital-call-request");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a seasonal capital call request score falls in. */
    public static String classifySeasonalCapitalCallRequest(double score) {
        if (score < 12.7) {
            return "high";
        }
        if (score < 73.2) {
            return "minimal";
        }
        if (score < 77.9) {
            return "watch";
        }
        if (score < 84.9) {
            return "elevated";
        }
        return "critical";
    }

    public static int seasonalCapitalCallRequestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a seasonal capital call request code in its canonical SCCR- form. */
    public static String normalizeSeasonalCapitalCallRequestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SCCR-")) {
            return clean;
        }
        return String.format("SCCR-%s", clean.replace(" ", "-"));
    }
}
