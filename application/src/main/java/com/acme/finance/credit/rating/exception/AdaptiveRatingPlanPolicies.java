package com.acme.finance.credit.rating.exception;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class AdaptiveRatingPlanPolicies {
    private AdaptiveRatingPlanPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptiveRatingPlan() {
        Policy policy = Retries.defaultPolicy("adaptive-rating-plan");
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

    public static double adaptiveRatingPlanWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.62;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 37552.0, in order. */
    public static int adaptiveRatingPlanBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 37552.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a adaptive rating plan code in its canonical ARP- form. */
    public static String normalizeAdaptiveRatingPlanCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ARP-")) {
            return clean;
        }
        return String.format("ARP-%s", clean.replace(" ", "-"));
    }
}
