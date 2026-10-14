package com.acme.finance.credit.exposure.overrideitem;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ExposureOverridePolicies {
    private ExposureOverridePolicies() {}

    /** Puts a exposure override code in its canonical EO- form. */
    public static String normalizeExposureOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("EO-")) {
            return clean;
        }
        return String.format("EO-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeExposureOverride() {
        Policy policy = Retries.defaultPolicy("exposure-override");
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

    /** Names the band a exposure override score falls in. */
    public static String classifyExposureOverride(double score) {
        if (score < 27.4) {
            return "high";
        }
        if (score < 72.0) {
            return "ok";
        }
        if (score < 88.2) {
            return "minimal";
        }
        if (score < 98.5) {
            return "medium";
        }
        return "critical";
    }

    public static int exposureOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
