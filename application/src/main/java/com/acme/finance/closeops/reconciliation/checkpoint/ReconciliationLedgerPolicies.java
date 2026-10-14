package com.acme.finance.closeops.reconciliation.checkpoint;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class ReconciliationLedgerPolicies {
    private ReconciliationLedgerPolicies() {}

    /** Counts how many amounts fit in a budget of 60411.0, in order. */
    public static int reconciliationLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 60411.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeReconciliationLedger() {
        Policy policy = Retries.defaultPolicy("reconciliation-ledger");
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

    /** Puts a reconciliation ledger code in its canonical RL- form. */
    public static String normalizeReconciliationLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RL-")) {
            return clean;
        }
        return String.format("RL-%s", clean.replace(" ", "-"));
    }
}
