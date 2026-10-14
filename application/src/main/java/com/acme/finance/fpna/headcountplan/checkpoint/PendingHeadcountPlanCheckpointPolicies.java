package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class PendingHeadcountPlanCheckpointPolicies {
    private PendingHeadcountPlanCheckpointPolicies() {}

    /** Puts a pending headcount plan checkpoint code in its canonical PHPC- form. */
    public static String normalizePendingHeadcountPlanCheckpointCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PHPC-")) {
            return clean;
        }
        return String.format("PHPC-%s", clean.replace(" ", "-"));
    }

    public static String pendingHeadcountPlanCheckpointBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Counts how many amounts fit in a budget of 36366.0, in order. */
    public static int pendingHeadcountPlanCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 36366.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingHeadcountPlanCheckpoint() {
        Policy policy = Retries.defaultPolicy("pending-headcount-plan-checkpoint");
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
}
