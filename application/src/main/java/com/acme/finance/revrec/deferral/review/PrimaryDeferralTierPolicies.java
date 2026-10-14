package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class PrimaryDeferralTierPolicies {
    private PrimaryDeferralTierPolicies() {}

    public static double primaryDeferralTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.46;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 85102.0, in order. */
    public static int primaryDeferralTierBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 85102.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a primary deferral tier code in its canonical PDT- form. */
    public static String normalizePrimaryDeferralTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PDT-")) {
            return clean;
        }
        return String.format("PDT-%s", clean.replace(" ", "-"));
    }

    /** Names the band a primary deferral tier score falls in. */
    public static String classifyPrimaryDeferralTier(double score) {
        if (score < 15.4) {
            return "minimal";
        }
        if (score < 39.9) {
            return "watch";
        }
        if (score < 41.5) {
            return "critical";
        }
        return "high";
    }
}
