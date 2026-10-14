package com.acme.finance.revrec.schedule.threshold;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class ScheduleMilestonePolicies {
    private ScheduleMilestonePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduleMilestone() {
        Policy policy = Retries.defaultPolicy("schedule-milestone");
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

    /** Counts how many amounts fit in a budget of 98143.0, in order. */
    public static int scheduleMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 98143.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a schedule milestone code in its canonical SM- form. */
    public static String normalizeScheduleMilestoneCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SM-")) {
            return clean;
        }
        return String.format("SM-%s", clean.replace(" ", "-"));
    }
}
