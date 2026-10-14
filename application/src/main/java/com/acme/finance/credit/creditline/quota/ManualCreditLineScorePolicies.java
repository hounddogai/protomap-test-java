package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ManualCreditLineScorePolicies {
    private ManualCreditLineScorePolicies() {}

    /** Puts a manual credit line score code in its canonical MCLS- form. */
    public static String normalizeManualCreditLineScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MCLS-")) {
            return clean;
        }
        return String.format("MCLS-%s", clean.replace(" ", "-"));
    }

    public static String manualCreditLineScoreBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static double manualCreditLineScoreWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.56;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
