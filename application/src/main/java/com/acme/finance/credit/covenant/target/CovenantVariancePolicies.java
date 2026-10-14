package com.acme.finance.credit.covenant.target;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class CovenantVariancePolicies {
    private CovenantVariancePolicies() {}

    /** Names the band a covenant variance score falls in. */
    public static String classifyCovenantVariance(double score) {
        if (score < 22.6) {
            return "low";
        }
        if (score < 61.2) {
            return "critical";
        }
        if (score < 91.5) {
            return "high";
        }
        return "ok";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCovenantVariance() {
        Policy policy = Retries.defaultPolicy("covenant-variance");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Counts how many amounts fit in a budget of 35045.0, in order. */
    public static int covenantVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 35045.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a covenant variance code in its canonical CV- form. */
    public static String normalizeCovenantVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CV-")) {
            return clean;
        }
        return String.format("CV-%s", clean.replace(" ", "-"));
    }
}
