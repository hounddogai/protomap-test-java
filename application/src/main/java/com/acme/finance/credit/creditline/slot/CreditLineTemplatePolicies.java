package com.acme.finance.credit.creditline.slot;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class CreditLineTemplatePolicies {
    private CreditLineTemplatePolicies() {}

    public static String creditLineTemplateBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Counts how many amounts fit in a budget of 18876.0, in order. */
    public static int creditLineTemplateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 18876.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a credit line template score falls in. */
    public static String classifyCreditLineTemplate(double score) {
        if (score < 17.6) {
            return "ok";
        }
        if (score < 20.5) {
            return "watch";
        }
        return "high";
    }

    /** Puts a credit line template code in its canonical CLT- form. */
    public static String normalizeCreditLineTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CLT-")) {
            return clean;
        }
        return String.format("CLT-%s", clean.replace(" ", "-"));
    }
}
