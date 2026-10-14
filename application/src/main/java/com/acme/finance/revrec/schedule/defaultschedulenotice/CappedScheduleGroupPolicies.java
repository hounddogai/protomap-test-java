package com.acme.finance.revrec.schedule.defaultschedulenotice;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class CappedScheduleGroupPolicies {
    private CappedScheduleGroupPolicies() {}

    /** Names the band a capped schedule group score falls in. */
    public static String classifyCappedScheduleGroup(double score) {
        if (score < 10.9) {
            return "critical";
        }
        if (score < 24.9) {
            return "minimal";
        }
        if (score < 61.2) {
            return "medium";
        }
        if (score < 81.4) {
            return "watch";
        }
        return "high";
    }

    /** Puts a capped schedule group code in its canonical CSG- form. */
    public static String normalizeCappedScheduleGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CSG-")) {
            return clean;
        }
        return String.format("CSG-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCappedScheduleGroup() {
        Policy policy = Retries.defaultPolicy("capped-schedule-group");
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

    public static int cappedScheduleGroupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}
