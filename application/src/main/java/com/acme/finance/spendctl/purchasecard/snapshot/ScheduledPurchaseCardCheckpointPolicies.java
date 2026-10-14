package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class ScheduledPurchaseCardCheckpointPolicies {
    private ScheduledPurchaseCardCheckpointPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledPurchaseCardCheckpoint() {
        Policy policy = Retries.defaultPolicy("scheduled-purchase-card-checkpoint");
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

    /** Counts how many amounts fit in a budget of 82072.0, in order. */
    public static int scheduledPurchaseCardCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 82072.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a scheduled purchase card checkpoint code in its canonical SPCC- form. */
    public static String normalizeScheduledPurchaseCardCheckpointCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPCC-")) {
            return clean;
        }
        return String.format("SPCC-%s", clean.replace(" ", "-"));
    }

    public static String scheduledPurchaseCardCheckpointBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
