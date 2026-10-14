package com.acme.finance.fpna.driver.quota;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class DriverQuotaPolicies {
    private DriverQuotaPolicies() {}

    public static double driverQuotaWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.02;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a driver quota code in its canonical DQ- form. */
    public static String normalizeDriverQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DQ-")) {
            return clean;
        }
        return String.format("DQ-%s", clean.replace(" ", "-"));
    }

    public static int driverQuotaSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    public static String driverQuotaBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
