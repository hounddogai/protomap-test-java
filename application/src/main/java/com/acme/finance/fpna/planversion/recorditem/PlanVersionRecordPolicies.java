package com.acme.finance.fpna.planversion.recorditem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PlanVersionRecordPolicies {
    private PlanVersionRecordPolicies() {}

    public static int planVersionRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Puts a plan version record code in its canonical PVR- form. */
    public static String normalizePlanVersionRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PVR-")) {
            return clean;
        }
        return String.format("PVR-%s", clean.replace(" ", "-"));
    }

    public static String planVersionRecordBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a plan version record score falls in. */
    public static String classifyPlanVersionRecord(double score) {
        if (score < 40.7) {
            return "minimal";
        }
        if (score < 53.4) {
            return "ok";
        }
        if (score < 68.8) {
            return "high";
        }
        return "medium";
    }
}
