package com.acme.finance.fpna.planversion.policy;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class FallbackPlanVersionPolicyPolicies {
    private FallbackPlanVersionPolicyPolicies() {}

    public static double fallbackPlanVersionPolicyWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.11;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 90073.0, in order. */
    public static int fallbackPlanVersionPolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 90073.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackPlanVersionPolicy() {
        Policy policy = Retries.defaultPolicy("fallback-plan-version-policy");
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

    /** Puts a fallback plan version policy code in its canonical FPVP- form. */
    public static String normalizeFallbackPlanVersionPolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FPVP-")) {
            return clean;
        }
        return String.format("FPVP-%s", clean.replace(" ", "-"));
    }
}
