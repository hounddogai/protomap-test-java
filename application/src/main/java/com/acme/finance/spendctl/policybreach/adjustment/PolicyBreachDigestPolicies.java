package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachDigestPolicies {
    private PolicyBreachDigestPolicies() {}

    /** Puts a policy breach digest code in its canonical PBD- form. */
    public static String normalizePolicyBreachDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PBD-")) {
            return clean;
        }
        return String.format("PBD-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 943.0, in order. */
    public static int policyBreachDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 943.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePolicyBreachDigest() {
        Policy policy = Retries.defaultPolicy("policy-breach-digest");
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
