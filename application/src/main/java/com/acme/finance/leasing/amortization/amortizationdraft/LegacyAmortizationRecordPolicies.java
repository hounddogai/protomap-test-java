package com.acme.finance.leasing.amortization.amortizationdraft;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LegacyAmortizationRecordPolicies {
    private LegacyAmortizationRecordPolicies() {}

    public static double legacyAmortizationRecordWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.12;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a legacy amortization record code in its canonical LAR- form. */
    public static String normalizeLegacyAmortizationRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LAR-")) {
            return clean;
        }
        return String.format("LAR-%s", clean.replace(" ", "-"));
    }

    public static int legacyAmortizationRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }
}
