package com.acme.finance.closeops.accrual.draft;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class AccrualMetricPolicies {
    private AccrualMetricPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAccrualMetric() {
        Policy policy = Retries.defaultPolicy("accrual-metric");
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

    public static int accrualMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a accrual metric code in its canonical AM- form. */
    public static String normalizeAccrualMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AM-")) {
            return clean;
        }
        return String.format("AM-%s", clean.replace(" ", "-"));
    }
}
