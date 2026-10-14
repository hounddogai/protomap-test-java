package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.Locale;

public final class GlobalForecastReservationPolicies {
    private GlobalForecastReservationPolicies() {}

    public static int globalForecastReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a global forecast reservation code in its canonical GFR- form. */
    public static String normalizeGlobalForecastReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GFR-")) {
            return clean;
        }
        return String.format("GFR-%s", clean.replace(" ", "-"));
    }
}
