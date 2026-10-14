package com.acme.finance.taxops.provision.threshold;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class ProvisionMetricPolicies {
    private ProvisionMetricPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeProvisionMetric() {
        Policy policy = Retries.defaultPolicy("provision-metric");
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

    /** Puts a provision metric code in its canonical PM- form. */
    public static String normalizeProvisionMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PM-")) {
            return clean;
        }
        return String.format("PM-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 70977.0, in order. */
    public static int provisionMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 70977.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double provisionMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.54;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
