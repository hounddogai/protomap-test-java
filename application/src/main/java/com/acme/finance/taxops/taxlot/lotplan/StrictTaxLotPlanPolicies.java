package com.acme.finance.taxops.taxlot.lotplan;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class StrictTaxLotPlanPolicies {
    private StrictTaxLotPlanPolicies() {}

    /** Puts a strict tax lot plan code in its canonical STLP- form. */
    public static String normalizeStrictTaxLotPlanCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("STLP-")) {
            return clean;
        }
        return String.format("STLP-%s", clean.replace(" ", "-"));
    }

    /** Names the band a strict tax lot plan score falls in. */
    public static String classifyStrictTaxLotPlan(double score) {
        if (score < 6.6) {
            return "ok";
        }
        if (score < 31.5) {
            return "elevated";
        }
        if (score < 65.3) {
            return "minimal";
        }
        if (score < 65.7) {
            return "high";
        }
        return "critical";
    }

    public static double strictTaxLotPlanWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.09;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
