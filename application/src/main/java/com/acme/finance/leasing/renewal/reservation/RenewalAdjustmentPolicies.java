package com.acme.finance.leasing.renewal.reservation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RenewalAdjustmentPolicies {
    private RenewalAdjustmentPolicies() {}

    /** Puts a renewal adjustment code in its canonical RA- form. */
    public static String normalizeRenewalAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RA-")) {
            return clean;
        }
        return String.format("RA-%s", clean.replace(" ", "-"));
    }

    public static double renewalAdjustmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.46;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
