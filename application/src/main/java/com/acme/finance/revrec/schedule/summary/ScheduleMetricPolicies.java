package com.acme.finance.revrec.schedule.summary;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ScheduleMetricPolicies {
    private ScheduleMetricPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduleMetric() {
        Policy policy = Retries.defaultPolicy("schedule-metric");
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

    public static double scheduleMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.84;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a schedule metric code in its canonical SM- form. */
    public static String normalizeScheduleMetricCode(String code) {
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
