package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class SeasonalCapitalCallReservationPolicies {
    private SeasonalCapitalCallReservationPolicies() {}

    /** Puts a seasonal capital call reservation code in its canonical SCCR- form. */
    public static String normalizeSeasonalCapitalCallReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SCCR-")) {
            return clean;
        }
        return String.format("SCCR-%s", clean.replace(" ", "-"));
    }

    public static double seasonalCapitalCallReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.25;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int seasonalCapitalCallReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
