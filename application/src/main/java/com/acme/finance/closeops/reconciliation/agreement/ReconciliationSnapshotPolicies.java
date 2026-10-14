package com.acme.finance.closeops.reconciliation.agreement;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class ReconciliationSnapshotPolicies {
    private ReconciliationSnapshotPolicies() {}

    public static int reconciliationSnapshotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a reconciliation snapshot code in its canonical RS- form. */
    public static String normalizeReconciliationSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RS-")) {
            return clean;
        }
        return String.format("RS-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeReconciliationSnapshot() {
        Policy policy = Retries.defaultPolicy("reconciliation-snapshot");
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

    /** Counts how many amounts fit in a budget of 84460.0, in order. */
    public static int reconciliationSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 84460.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
