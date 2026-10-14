package com.acme.finance.investor.nav.slot;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ScheduledNavSlotPolicies {
    private ScheduledNavSlotPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledNavSlot() {
        Policy policy = Retries.defaultPolicy("scheduled-nav-slot");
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

    /** Puts a scheduled nav slot code in its canonical SNS- form. */
    public static String normalizeScheduledNavSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SNS-")) {
            return clean;
        }
        return String.format("SNS-%s", clean.replace(" ", "-"));
    }

    public static int scheduledNavSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    public static double scheduledNavSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.89;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
