package com.acme.finance.fpna.driver.request;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class GlobalDriverNoticePolicies {
    private GlobalDriverNoticePolicies() {}

    /** Puts a global driver notice code in its canonical GDN- form. */
    public static String normalizeGlobalDriverNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GDN-")) {
            return clean;
        }
        return String.format("GDN-%s", clean.replace(" ", "-"));
    }

    /** Names the band a global driver notice score falls in. */
    public static String classifyGlobalDriverNotice(double score) {
        if (score < 45.6) {
            return "low";
        }
        if (score < 69.5) {
            return "medium";
        }
        if (score < 76.6) {
            return "minimal";
        }
        if (score < 85.8) {
            return "high";
        }
        return "critical";
    }

    public static String globalDriverNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
