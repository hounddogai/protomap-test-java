package com.acme.finance.regreport.template.preference;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class TemplatePreferencePolicies {
    private TemplatePreferencePolicies() {}

    /** Counts how many amounts fit in a budget of 98645.0, in order. */
    public static int templatePreferenceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 98645.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a template preference score falls in. */
    public static String classifyTemplatePreference(double score) {
        if (score < 6.8) {
            return "critical";
        }
        if (score < 33.4) {
            return "elevated";
        }
        if (score < 97.6) {
            return "watch";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTemplatePreference() {
        Policy policy = Retries.defaultPolicy("template-preference");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
