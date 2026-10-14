package com.acme.finance.taxops.withholding.estimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ScheduledWithholdingNoticePolicies {
    private ScheduledWithholdingNoticePolicies() {}

    /** Puts a scheduled withholding notice code in its canonical SWN- form. */
    public static String normalizeScheduledWithholdingNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SWN-")) {
            return clean;
        }
        return String.format("SWN-%s", clean.replace(" ", "-"));
    }

    public static String scheduledWithholdingNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static double scheduledWithholdingNoticeWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.69;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
