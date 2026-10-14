package com.acme.finance.closeops.reconciliation.cycle;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class GlobalReconciliationSummaryPolicies {
    private GlobalReconciliationSummaryPolicies() {}

    public static int globalReconciliationSummarySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalReconciliationSummary() {
        Policy policy = Retries.defaultPolicy("global-reconciliation-summary");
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

    /** Puts a global reconciliation summary code in its canonical GRS- form. */
    public static String normalizeGlobalReconciliationSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GRS-")) {
            return clean;
        }
        return String.format("GRS-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 62727.0, in order. */
    public static int globalReconciliationSummaryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 62727.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
