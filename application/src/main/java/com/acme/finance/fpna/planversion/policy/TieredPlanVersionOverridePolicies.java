package com.acme.finance.fpna.planversion.policy;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class TieredPlanVersionOverridePolicies {
    private TieredPlanVersionOverridePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredPlanVersionOverride() {
        Policy policy = Retries.defaultPolicy("tiered-plan-version-override");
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

    public static double tieredPlanVersionOverrideWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.3;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 72650.0, in order. */
    public static int tieredPlanVersionOverrideBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 72650.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a tiered plan version override code in its canonical TPVO- form. */
    public static String normalizeTieredPlanVersionOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TPVO-")) {
            return clean;
        }
        return String.format("TPVO-%s", clean.replace(" ", "-"));
    }
}
