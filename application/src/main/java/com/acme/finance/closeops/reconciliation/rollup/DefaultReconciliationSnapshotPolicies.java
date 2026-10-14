package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class DefaultReconciliationSnapshotPolicies {
    private DefaultReconciliationSnapshotPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultReconciliationSnapshot() {
        Policy policy = Retries.defaultPolicy("default-reconciliation-snapshot");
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

    /** Puts a default reconciliation snapshot code in its canonical DRS- form. */
    public static String normalizeDefaultReconciliationSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DRS-")) {
            return clean;
        }
        return String.format("DRS-%s", clean.replace(" ", "-"));
    }
}
