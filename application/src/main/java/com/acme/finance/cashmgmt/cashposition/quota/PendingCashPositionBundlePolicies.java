package com.acme.finance.cashmgmt.cashposition.quota;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PendingCashPositionBundlePolicies {
    private PendingCashPositionBundlePolicies() {}

    public static String pendingCashPositionBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int pendingCashPositionBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a pending cash position bundle code in its canonical PCPB- form. */
    public static String normalizePendingCashPositionBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCPB-")) {
            return clean;
        }
        return String.format("PCPB-%s", clean.replace(" ", "-"));
    }

    /** Names the band a pending cash position bundle score falls in. */
    public static String classifyPendingCashPositionBundle(double score) {
        if (score < 9.5) {
            return "high";
        }
        if (score < 11.7) {
            return "ok";
        }
        if (score < 22.1) {
            return "watch";
        }
        if (score < 90.4) {
            return "medium";
        }
        return "critical";
    }
}
