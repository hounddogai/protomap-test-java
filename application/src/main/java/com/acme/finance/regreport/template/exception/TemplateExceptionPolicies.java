package com.acme.finance.regreport.template.exception;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class TemplateExceptionPolicies {
    private TemplateExceptionPolicies() {}

    /** Counts how many amounts fit in a budget of 64069.0, in order. */
    public static int templateExceptionBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 64069.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a template exception score falls in. */
    public static String classifyTemplateException(double score) {
        if (score < 1.2) {
            return "high";
        }
        if (score < 16.6) {
            return "ok";
        }
        if (score < 28.6) {
            return "elevated";
        }
        if (score < 32.1) {
            return "medium";
        }
        return "critical";
    }

    public static double templateExceptionWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.78;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
