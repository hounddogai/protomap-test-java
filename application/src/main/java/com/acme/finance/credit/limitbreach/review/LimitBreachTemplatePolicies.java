package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class LimitBreachTemplatePolicies {
    private LimitBreachTemplatePolicies() {}

    /** Counts how many amounts fit in a budget of 5566.0, in order. */
    public static int limitBreachTemplateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 5566.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a limit breach template code in its canonical LBT- form. */
    public static String normalizeLimitBreachTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LBT-")) {
            return clean;
        }
        return String.format("LBT-%s", clean.replace(" ", "-"));
    }

    public static int limitBreachTemplateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    public static double limitBreachTemplateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.2;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
