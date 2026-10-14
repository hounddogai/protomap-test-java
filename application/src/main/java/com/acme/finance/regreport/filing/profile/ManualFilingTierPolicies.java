package com.acme.finance.regreport.filing.profile;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ManualFilingTierPolicies {
    private ManualFilingTierPolicies() {}

    public static String manualFilingTierBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static int manualFilingTierSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    public static double manualFilingTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.17;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a manual filing tier code in its canonical MFT- form. */
    public static String normalizeManualFilingTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MFT-")) {
            return clean;
        }
        return String.format("MFT-%s", clean.replace(" ", "-"));
    }
}
