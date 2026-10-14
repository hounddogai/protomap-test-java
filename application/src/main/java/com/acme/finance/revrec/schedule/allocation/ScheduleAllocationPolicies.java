package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ScheduleAllocationPolicies {
    private ScheduleAllocationPolicies() {}

    /** Puts a schedule allocation code in its canonical SA- form. */
    public static String normalizeScheduleAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SA-")) {
            return clean;
        }
        return String.format("SA-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduleAllocation() {
        Policy policy = Retries.defaultPolicy("schedule-allocation");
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
