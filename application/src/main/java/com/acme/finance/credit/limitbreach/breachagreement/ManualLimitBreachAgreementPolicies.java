package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class ManualLimitBreachAgreementPolicies {
    private ManualLimitBreachAgreementPolicies() {}

    /** Counts how many amounts fit in a budget of 71901.0, in order. */
    public static int manualLimitBreachAgreementBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 71901.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a manual limit breach agreement code in its canonical MLBA- form. */
    public static String normalizeManualLimitBreachAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MLBA-")) {
            return clean;
        }
        return String.format("MLBA-%s", clean.replace(" ", "-"));
    }

    /** Names the band a manual limit breach agreement score falls in. */
    public static String classifyManualLimitBreachAgreement(double score) {
        if (score < 37.7) {
            return "watch";
        }
        if (score < 47.3) {
            return "minimal";
        }
        if (score < 88.1) {
            return "critical";
        }
        if (score < 95.3) {
            return "ok";
        }
        return "elevated";
    }

    public static double manualLimitBreachAgreementWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.33;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
