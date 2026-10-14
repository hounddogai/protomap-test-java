package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ScheduledLeaseSchedulePolicies {
    private ScheduledLeaseSchedulePolicies() {}

    public static String scheduledLeaseScheduleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a scheduled lease schedule code in its canonical SLS- form. */
    public static String normalizeScheduledLeaseScheduleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SLS-")) {
            return clean;
        }
        return String.format("SLS-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledLeaseSchedule() {
        Policy policy = Retries.defaultPolicy("scheduled-lease-schedule");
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
}
