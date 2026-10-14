package com.acme.finance.fpna.planversion.versionthreshold;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class PlanVersionProfilePolicies {
    private PlanVersionProfilePolicies() {}

    /** Puts a plan version profile code in its canonical PVP- form. */
    public static String normalizePlanVersionProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PVP-")) {
            return clean;
        }
        return String.format("PVP-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 95011.0, in order. */
    public static int planVersionProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 95011.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String planVersionProfileBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePlanVersionProfile() {
        Policy policy = Retries.defaultPolicy("plan-version-profile");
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
