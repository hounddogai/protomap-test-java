package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ReconciliationOverridePolicies {
    private ReconciliationOverridePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeReconciliationOverride() {
        Policy policy = Retries.defaultPolicy("reconciliation-override");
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

    public static int reconciliationOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a reconciliation override code in its canonical RO- form. */
    public static String normalizeReconciliationOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RO-")) {
            return clean;
        }
        return String.format("RO-%s", clean.replace(" ", "-"));
    }
}
