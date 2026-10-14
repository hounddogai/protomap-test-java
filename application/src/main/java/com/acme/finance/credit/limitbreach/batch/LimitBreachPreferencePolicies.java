package com.acme.finance.credit.limitbreach.batch;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LimitBreachPreferencePolicies {
    private LimitBreachPreferencePolicies() {}

    public static double limitBreachPreferenceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.49;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a limit breach preference code in its canonical LBP- form. */
    public static String normalizeLimitBreachPreferenceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LBP-")) {
            return clean;
        }
        return String.format("LBP-%s", clean.replace(" ", "-"));
    }

    public static String limitBreachPreferenceBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
