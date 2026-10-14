package com.acme.finance.revrec.deferral.schedule;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class DeferralSchedulePolicies {
    private DeferralSchedulePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDeferralSchedule() {
        Policy policy = Retries.defaultPolicy("deferral-schedule");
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

    /** Puts a deferral schedule code in its canonical DS- form. */
    public static String normalizeDeferralScheduleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DS-")) {
            return clean;
        }
        return String.format("DS-%s", clean.replace(" ", "-"));
    }
}
