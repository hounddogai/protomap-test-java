package com.acme.finance.revrec.deferral.allocation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class DeferralClaimPolicies {
    private DeferralClaimPolicies() {}

    public static double deferralClaimWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.94;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a deferral claim code in its canonical DC- form. */
    public static String normalizeDeferralClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DC-")) {
            return clean;
        }
        return String.format("DC-%s", clean.replace(" ", "-"));
    }

    public static String deferralClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
