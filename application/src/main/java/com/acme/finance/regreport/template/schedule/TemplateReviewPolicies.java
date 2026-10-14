package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class TemplateReviewPolicies {
    private TemplateReviewPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTemplateReview() {
        Policy policy = Retries.defaultPolicy("template-review");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a template review score falls in. */
    public static String classifyTemplateReview(double score) {
        if (score < 57.4) {
            return "watch";
        }
        if (score < 63.4) {
            return "low";
        }
        return "high";
    }

    /** Counts how many amounts fit in a budget of 30401.0, in order. */
    public static int templateReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 30401.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a template review code in its canonical TR- form. */
    public static String normalizeTemplateReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TR-")) {
            return clean;
        }
        return String.format("TR-%s", clean.replace(" ", "-"));
    }
}
