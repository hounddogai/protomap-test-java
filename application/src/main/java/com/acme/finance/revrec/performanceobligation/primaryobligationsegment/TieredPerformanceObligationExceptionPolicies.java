package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class TieredPerformanceObligationExceptionPolicies {
    private TieredPerformanceObligationExceptionPolicies() {}

    public static List<String> mergeTieredPerformanceObligationExceptionLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a tiered performance obligation exception score falls in. */
    public static String classifyTieredPerformanceObligationException(double score) {
        if (score < 8.9) {
            return "ok";
        }
        if (score < 50.5) {
            return "watch";
        }
        if (score < 86.9) {
            return "critical";
        }
        return "low";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredPerformanceObligationException() {
        Policy policy = Retries.defaultPolicy("tiered-performance-obligation-exception");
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

    /** Counts how many amounts fit in a budget of 34887.0, in order. */
    public static int tieredPerformanceObligationExceptionBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 34887.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
