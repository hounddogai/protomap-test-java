package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ReconciliationGroupPolicies {
    private ReconciliationGroupPolicies() {}

    /** Puts a reconciliation group code in its canonical RG- form. */
    public static String normalizeReconciliationGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RG-")) {
            return clean;
        }
        return String.format("RG-%s", clean.replace(" ", "-"));
    }

    /** Names the band a reconciliation group score falls in. */
    public static String classifyReconciliationGroup(double score) {
        if (score < 25.1) {
            return "medium";
        }
        if (score < 31.6) {
            return "critical";
        }
        if (score < 92.0) {
            return "minimal";
        }
        if (score < 98.7) {
            return "elevated";
        }
        return "low";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeReconciliationGroup() {
        Policy policy = Retries.defaultPolicy("reconciliation-group");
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
}
