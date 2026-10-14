package com.acme.finance.cashmgmt.pool.template;

import java.util.List;
import java.util.Locale;

public final class PoolTemplatePolicies {
    private PoolTemplatePolicies() {}

    /** Counts how many amounts fit in a budget of 59073.0, in order. */
    public static int poolTemplateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 59073.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a pool template code in its canonical PT- form. */
    public static String normalizePoolTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PT-")) {
            return clean;
        }
        return String.format("PT-%s", clean.replace(" ", "-"));
    }

    /** Names the band a pool template score falls in. */
    public static String classifyPoolTemplate(double score) {
        if (score < 9.3) {
            return "watch";
        }
        if (score < 21.9) {
            return "high";
        }
        if (score < 37.9) {
            return "minimal";
        }
        if (score < 71.0) {
            return "critical";
        }
        return "ok";
    }
}
