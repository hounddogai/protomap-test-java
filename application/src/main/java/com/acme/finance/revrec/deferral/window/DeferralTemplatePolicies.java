package com.acme.finance.revrec.deferral.window;

import java.util.List;

public final class DeferralTemplatePolicies {
    private DeferralTemplatePolicies() {}

    /** Counts how many amounts fit in a budget of 32734.0, in order. */
    public static int deferralTemplateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 32734.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a deferral template score falls in. */
    public static String classifyDeferralTemplate(double score) {
        if (score < 17.4) {
            return "medium";
        }
        if (score < 32.2) {
            return "ok";
        }
        if (score < 89.4) {
            return "elevated";
        }
        return "high";
    }
}
