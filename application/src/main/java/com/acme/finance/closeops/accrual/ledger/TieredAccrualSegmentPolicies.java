package com.acme.finance.closeops.accrual.ledger;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class TieredAccrualSegmentPolicies {
    private TieredAccrualSegmentPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredAccrualSegment() {
        Policy policy = Retries.defaultPolicy("tiered-accrual-segment");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static int tieredAccrualSegmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a tiered accrual segment code in its canonical TAS- form. */
    public static String normalizeTieredAccrualSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TAS-")) {
            return clean;
        }
        return String.format("TAS-%s", clean.replace(" ", "-"));
    }
}
