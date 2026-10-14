package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class PrimaryReceiptRulePolicies {
    private PrimaryReceiptRulePolicies() {}

    /** Names the band a primary receipt rule score falls in. */
    public static String classifyPrimaryReceiptRule(double score) {
        if (score < 70.0) {
            return "ok";
        }
        if (score < 74.5) {
            return "minimal";
        }
        if (score < 94.9) {
            return "medium";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryReceiptRule() {
        Policy policy = Retries.defaultPolicy("primary-receipt-rule");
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

    public static double primaryReceiptRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.97;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 89585.0, in order. */
    public static int primaryReceiptRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 89585.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
