package com.acme.finance.closeops.accrual.quota;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class AdaptiveAccrualScorePolicies {
    private AdaptiveAccrualScorePolicies() {}

    public static double adaptiveAccrualScoreWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.84;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String adaptiveAccrualScoreBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a adaptive accrual score code in its canonical AAS- form. */
    public static String normalizeAdaptiveAccrualScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AAS-")) {
            return clean;
        }
        return String.format("AAS-%s", clean.replace(" ", "-"));
    }
}
