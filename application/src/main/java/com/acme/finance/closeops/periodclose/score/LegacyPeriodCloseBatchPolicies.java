package com.acme.finance.closeops.periodclose.score;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class LegacyPeriodCloseBatchPolicies {
    private LegacyPeriodCloseBatchPolicies() {}

    /** Counts how many amounts fit in a budget of 39858.0, in order. */
    public static int legacyPeriodCloseBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 39858.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double legacyPeriodCloseBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.27;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLegacyPeriodCloseBatch() {
        Policy policy = Retries.defaultPolicy("legacy-period-close-batch");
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

    /** Puts a legacy period close batch code in its canonical LPCB- form. */
    public static String normalizeLegacyPeriodCloseBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LPCB-")) {
            return clean;
        }
        return String.format("LPCB-%s", clean.replace(" ", "-"));
    }
}
