package com.acme.finance.revrec.schedule.schedulenotice;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class DefaultScheduleMilestonePolicies {
    private DefaultScheduleMilestonePolicies() {}

    public static double defaultScheduleMilestoneWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.58;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String defaultScheduleMilestoneBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultScheduleMilestone() {
        Policy policy = Retries.defaultPolicy("default-schedule-milestone");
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

    /** Puts a default schedule milestone code in its canonical DSM- form. */
    public static String normalizeDefaultScheduleMilestoneCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DSM-")) {
            return clean;
        }
        return String.format("DSM-%s", clean.replace(" ", "-"));
    }
}
