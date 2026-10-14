package com.acme.finance.taxops.withholding.proposal;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class WithholdingNoticePolicies {
    private WithholdingNoticePolicies() {}

    /** Names the band a withholding notice score falls in. */
    public static String classifyWithholdingNotice(double score) {
        if (score < 84.4) {
            return "critical";
        }
        if (score < 93.6) {
            return "medium";
        }
        return "minimal";
    }

    /** Counts how many amounts fit in a budget of 50712.0, in order. */
    public static int withholdingNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 50712.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWithholdingNotice() {
        Policy policy = Retries.defaultPolicy("withholding-notice");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static String withholdingNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
