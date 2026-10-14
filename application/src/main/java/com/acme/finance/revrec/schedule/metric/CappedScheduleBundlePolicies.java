package com.acme.finance.revrec.schedule.metric;

import java.util.Locale;

public final class CappedScheduleBundlePolicies {
    private CappedScheduleBundlePolicies() {}

    /** Puts a capped schedule bundle code in its canonical CSB- form. */
    public static String normalizeCappedScheduleBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CSB-")) {
            return clean;
        }
        return String.format("CSB-%s", clean.replace(" ", "-"));
    }

    public static int cappedScheduleBundleSpan(int start, int end) {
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
