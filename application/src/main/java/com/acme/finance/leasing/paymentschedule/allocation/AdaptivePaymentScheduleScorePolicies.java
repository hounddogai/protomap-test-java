package com.acme.finance.leasing.paymentschedule.allocation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class AdaptivePaymentScheduleScorePolicies {
    private AdaptivePaymentScheduleScorePolicies() {}

    /** Names the band a adaptive payment schedule score score falls in. */
    public static String classifyAdaptivePaymentScheduleScore(double score) {
        if (score < 22.5) {
            return "minimal";
        }
        if (score < 60.2) {
            return "low";
        }
        return "elevated";
    }

    /** Puts a adaptive payment schedule score code in its canonical APSS- form. */
    public static String normalizeAdaptivePaymentScheduleScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("APSS-")) {
            return clean;
        }
        return String.format("APSS-%s", clean.replace(" ", "-"));
    }

    public static double adaptivePaymentScheduleScoreWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.14;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
