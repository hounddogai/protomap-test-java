package com.acme.finance.regreport.template.plan;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class TemplateDigestPolicies {
    private TemplateDigestPolicies() {}

    /** Names the band a template digest score falls in. */
    public static String classifyTemplateDigest(double score) {
        if (score < 15.6) {
            return "ok";
        }
        if (score < 96.9) {
            return "low";
        }
        return "minimal";
    }

    public static String templateDigestBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Counts how many amounts fit in a budget of 93922.0, in order. */
    public static int templateDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 93922.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
