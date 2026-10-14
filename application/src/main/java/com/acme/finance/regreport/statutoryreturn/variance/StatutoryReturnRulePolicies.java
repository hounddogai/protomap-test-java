package com.acme.finance.regreport.statutoryreturn.variance;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class StatutoryReturnRulePolicies {
    private StatutoryReturnRulePolicies() {}

    public static double statutoryReturnRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.38;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a statutory return rule score falls in. */
    public static String classifyStatutoryReturnRule(double score) {
        if (score < 3.4) {
            return "high";
        }
        if (score < 13.8) {
            return "low";
        }
        if (score < 48.0) {
            return "ok";
        }
        if (score < 94.8) {
            return "watch";
        }
        return "minimal";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStatutoryReturnRule() {
        Policy policy = Retries.defaultPolicy("statutory-return-rule");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Counts how many amounts fit in a budget of 29870.0, in order. */
    public static int statutoryReturnRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 29870.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
