package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class WeightedPoolTemplatePolicies {
    private WeightedPoolTemplatePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedPoolTemplate() {
        Policy policy = Retries.defaultPolicy("weighted-pool-template");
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

    /** Puts a weighted pool template code in its canonical WPT- form. */
    public static String normalizeWeightedPoolTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WPT-")) {
            return clean;
        }
        return String.format("WPT-%s", clean.replace(" ", "-"));
    }

    public static int weightedPoolTemplateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 75814.0, in order. */
    public static int weightedPoolTemplateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 75814.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
