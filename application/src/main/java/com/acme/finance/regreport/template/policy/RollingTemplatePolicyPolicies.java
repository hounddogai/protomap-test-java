package com.acme.finance.regreport.template.policy;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class RollingTemplatePolicyPolicies {
    private RollingTemplatePolicyPolicies() {}

    public static double rollingTemplatePolicyWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.16;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a rolling template policy score falls in. */
    public static String classifyRollingTemplatePolicy(double score) {
        if (score < 22.5) {
            return "high";
        }
        if (score < 56.9) {
            return "elevated";
        }
        return "watch";
    }

    /** Puts a rolling template policy code in its canonical RTP- form. */
    public static String normalizeRollingTemplatePolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RTP-")) {
            return clean;
        }
        return String.format("RTP-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 2843.0, in order. */
    public static int rollingTemplatePolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 2843.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
