package com.acme.finance.leasing.renewal.forecast;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RenewalNoticePolicies {
    private RenewalNoticePolicies() {}

    public static int renewalNoticeSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a renewal notice code in its canonical RN- form. */
    public static String normalizeRenewalNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RN-")) {
            return clean;
        }
        return String.format("RN-%s", clean.replace(" ", "-"));
    }

    public static String renewalNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
