package com.acme.finance.revrec.schedule.schedulebatch;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class FallbackScheduleBatchPolicies {
    private FallbackScheduleBatchPolicies() {}

    /** Counts how many amounts fit in a budget of 12258.0, in order. */
    public static int fallbackScheduleBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 12258.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double fallbackScheduleBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.43;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackScheduleBatch() {
        Policy policy = Retries.defaultPolicy("fallback-schedule-batch");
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

    /** Puts a fallback schedule batch code in its canonical FSB- form. */
    public static String normalizeFallbackScheduleBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FSB-")) {
            return clean;
        }
        return String.format("FSB-%s", clean.replace(" ", "-"));
    }
}
