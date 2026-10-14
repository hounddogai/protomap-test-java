package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ScheduledLeaseEstimatePolicies {
    private ScheduledLeaseEstimatePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledLeaseEstimate() {
        Policy policy = Retries.defaultPolicy("scheduled-lease-estimate");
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

    /** Puts a scheduled lease estimate code in its canonical SLE- form. */
    public static String normalizeScheduledLeaseEstimateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SLE-")) {
            return clean;
        }
        return String.format("SLE-%s", clean.replace(" ", "-"));
    }
}
