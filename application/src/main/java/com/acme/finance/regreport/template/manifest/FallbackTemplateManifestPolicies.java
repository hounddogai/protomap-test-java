package com.acme.finance.regreport.template.manifest;

import com.acme.finance.kit.numbers.Numbers;

public final class FallbackTemplateManifestPolicies {
    private FallbackTemplateManifestPolicies() {}

    /** Names the band a fallback template manifest score falls in. */
    public static String classifyFallbackTemplateManifest(double score) {
        if (score < 23.9) {
            return "minimal";
        }
        if (score < 93.4) {
            return "high";
        }
        return "critical";
    }

    public static int fallbackTemplateManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    public static String fallbackTemplateManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
