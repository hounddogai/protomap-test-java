package com.acme.finance.credit.exposure.reservation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ExposureReservationPolicies {
    private ExposureReservationPolicies() {}

    /** Names the band a exposure reservation score falls in. */
    public static String classifyExposureReservation(double score) {
        if (score < 1.9) {
            return "ok";
        }
        if (score < 12.8) {
            return "watch";
        }
        if (score < 76.2) {
            return "medium";
        }
        if (score < 80.1) {
            return "high";
        }
        return "low";
    }

    public static int exposureReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    public static String exposureReservationBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Puts a exposure reservation code in its canonical ER- form. */
    public static String normalizeExposureReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ER-")) {
            return clean;
        }
        return String.format("ER-%s", clean.replace(" ", "-"));
    }
}
