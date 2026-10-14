package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class PolicyBreachTemplatePolicies {
    private PolicyBreachTemplatePolicies() {}

    /** Names the band a policy breach template score falls in. */
    public static String classifyPolicyBreachTemplate(double score) {
        if (score < 4.6) {
            return "high";
        }
        if (score < 10.6) {
            return "minimal";
        }
        if (score < 60.5) {
            return "watch";
        }
        return "elevated";
    }

    /** Counts how many amounts fit in a budget of 46547.0, in order. */
    public static int policyBreachTemplateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 46547.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int policyBreachTemplateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePolicyBreachTemplate() {
        Policy policy = Retries.defaultPolicy("policy-breach-template");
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
}
