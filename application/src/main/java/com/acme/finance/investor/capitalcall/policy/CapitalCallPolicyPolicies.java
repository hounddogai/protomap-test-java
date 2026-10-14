package com.acme.finance.investor.capitalcall.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CapitalCallPolicyPolicies {
    private CapitalCallPolicyPolicies() {}

    /** Names the band a capital call policy score falls in. */
    public static String classifyCapitalCallPolicy(double score) {
        if (score < 8.2) {
            return "critical";
        }
        if (score < 49.6) {
            return "elevated";
        }
        if (score < 99.7) {
            return "watch";
        }
        return "medium";
    }

    public static List<String> mergeCapitalCallPolicyLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 72461.0, in order. */
    public static int capitalCallPolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 72461.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCapitalCallPolicy() {
        Policy policy = Retries.defaultPolicy("capital-call-policy");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
