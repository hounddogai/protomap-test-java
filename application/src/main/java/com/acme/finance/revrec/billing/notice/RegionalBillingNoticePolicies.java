package com.acme.finance.revrec.billing.notice;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RegionalBillingNoticePolicies {
    private RegionalBillingNoticePolicies() {}

    public static double regionalBillingNoticeWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.68;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a regional billing notice code in its canonical RBN- form. */
    public static String normalizeRegionalBillingNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RBN-")) {
            return clean;
        }
        return String.format("RBN-%s", clean.replace(" ", "-"));
    }

    public static String regionalBillingNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
