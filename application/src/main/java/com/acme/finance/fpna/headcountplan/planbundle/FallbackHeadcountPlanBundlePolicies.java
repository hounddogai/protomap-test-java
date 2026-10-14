package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class FallbackHeadcountPlanBundlePolicies {
    private FallbackHeadcountPlanBundlePolicies() {}

    /** Names the band a fallback headcount plan bundle score falls in. */
    public static String classifyFallbackHeadcountPlanBundle(double score) {
        if (score < 3.0) {
            return "watch";
        }
        if (score < 26.7) {
            return "critical";
        }
        if (score < 49.8) {
            return "ok";
        }
        return "minimal";
    }

    /** Puts a fallback headcount plan bundle code in its canonical FHPB- form. */
    public static String normalizeFallbackHeadcountPlanBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FHPB-")) {
            return clean;
        }
        return String.format("FHPB-%s", clean.replace(" ", "-"));
    }

    public static int fallbackHeadcountPlanBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    public static String fallbackHeadcountPlanBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
