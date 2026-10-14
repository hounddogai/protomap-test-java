package com.acme.finance.revrec.deferral.adjustment;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class DefaultDeferralSegmentPolicies {
    private DefaultDeferralSegmentPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultDeferralSegment() {
        Policy policy = Retries.defaultPolicy("default-deferral-segment");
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

    public static String defaultDeferralSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Counts how many amounts fit in a budget of 20257.0, in order. */
    public static int defaultDeferralSegmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 20257.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a default deferral segment score falls in. */
    public static String classifyDefaultDeferralSegment(double score) {
        if (score < 9.1) {
            return "medium";
        }
        if (score < 22.3) {
            return "critical";
        }
        if (score < 47.7) {
            return "ok";
        }
        return "minimal";
    }
}
