package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class WeightedAmortizationOverridePolicies {
    private WeightedAmortizationOverridePolicies() {}

    /** Counts how many amounts fit in a budget of 89275.0, in order. */
    public static int weightedAmortizationOverrideBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 89275.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a weighted amortization override code in its canonical WAO- form. */
    public static String normalizeWeightedAmortizationOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WAO-")) {
            return clean;
        }
        return String.format("WAO-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedAmortizationOverride() {
        Policy policy = Retries.defaultPolicy("weighted-amortization-override");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
