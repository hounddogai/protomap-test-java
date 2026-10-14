package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class TieredPeriodCloseAuditPolicies {
    private TieredPeriodCloseAuditPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredPeriodCloseAudit() {
        Policy policy = Retries.defaultPolicy("tiered-period-close-audit");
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

    /** Puts a tiered period close audit code in its canonical TPCA- form. */
    public static String normalizeTieredPeriodCloseAuditCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TPCA-")) {
            return clean;
        }
        return String.format("TPCA-%s", clean.replace(" ", "-"));
    }

    public static int tieredPeriodCloseAuditSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    public static String tieredPeriodCloseAuditBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
