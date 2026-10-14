package com.acme.finance.investor.distribution.variance;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class DistributionVariancePolicies {
    private DistributionVariancePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDistributionVariance() {
        Policy policy = Retries.defaultPolicy("distribution-variance");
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

    public static int distributionVarianceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 84725.0, in order. */
    public static int distributionVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 84725.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a distribution variance code in its canonical DV- form. */
    public static String normalizeDistributionVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DV-")) {
            return clean;
        }
        return String.format("DV-%s", clean.replace(" ", "-"));
    }
}
