package com.acme.finance.revrec.billing.metric;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class LenientBillingMetricPolicies {
    private LenientBillingMetricPolicies() {}

    /** Counts how many amounts fit in a budget of 60444.0, in order. */
    public static int lenientBillingMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 60444.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a lenient billing metric code in its canonical LBM- form. */
    public static String normalizeLenientBillingMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LBM-")) {
            return clean;
        }
        return String.format("LBM-%s", clean.replace(" ", "-"));
    }

    public static String lenientBillingMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLenientBillingMetric() {
        Policy policy = Retries.defaultPolicy("lenient-billing-metric");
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
}
