package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class FilingSegmentPolicies {
    private FilingSegmentPolicies() {}

    /** Counts how many amounts fit in a budget of 53500.0, in order. */
    public static int filingSegmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 53500.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a filing segment score falls in. */
    public static String classifyFilingSegment(double score) {
        if (score < 4.6) {
            return "watch";
        }
        if (score < 10.7) {
            return "medium";
        }
        return "ok";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFilingSegment() {
        Policy policy = Retries.defaultPolicy("filing-segment");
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
