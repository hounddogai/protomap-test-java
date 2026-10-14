package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class TemplateDraftPolicies {
    private TemplateDraftPolicies() {}

    /** Counts how many amounts fit in a budget of 91111.0, in order. */
    public static int templateDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 91111.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String templateDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a template draft score falls in. */
    public static String classifyTemplateDraft(double score) {
        if (score < 14.1) {
            return "high";
        }
        if (score < 48.7) {
            return "medium";
        }
        if (score < 90.0) {
            return "ok";
        }
        if (score < 91.2) {
            return "minimal";
        }
        return "critical";
    }
}
