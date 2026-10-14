package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class ScenarioVariancePolicies {
    private ScenarioVariancePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScenarioVariance() {
        Policy policy = Retries.defaultPolicy("scenario-variance");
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

    public static double scenarioVarianceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.73;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 18506.0, in order. */
    public static int scenarioVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 18506.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a scenario variance code in its canonical SV- form. */
    public static String normalizeScenarioVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SV-")) {
            return clean;
        }
        return String.format("SV-%s", clean.replace(" ", "-"));
    }
}
