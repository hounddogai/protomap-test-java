package com.acme.finance.fpna.driver.summary;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PrimaryDriverSchedulePolicies {
    private PrimaryDriverSchedulePolicies() {}

    /** Puts a primary driver schedule code in its canonical PDS- form. */
    public static String normalizePrimaryDriverScheduleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PDS-")) {
            return clean;
        }
        return String.format("PDS-%s", clean.replace(" ", "-"));
    }

    public static int primaryDriverScheduleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryDriverSchedule() {
        Policy policy = Retries.defaultPolicy("primary-driver-schedule");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
