package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachMilestonePolicies {
    private PolicyBreachMilestonePolicies() {}

    /** Counts how many amounts fit in a budget of 99686.0, in order. */
    public static int policyBreachMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 99686.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int policyBreachMilestoneSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a policy breach milestone code in its canonical PBM- form. */
    public static String normalizePolicyBreachMilestoneCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PBM-")) {
            return clean;
        }
        return String.format("PBM-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePolicyBreachMilestone() {
        Policy policy = Retries.defaultPolicy("policy-breach-milestone");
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
