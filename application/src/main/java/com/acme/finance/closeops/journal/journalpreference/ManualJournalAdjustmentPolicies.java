package com.acme.finance.closeops.journal.journalpreference;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class ManualJournalAdjustmentPolicies {
    private ManualJournalAdjustmentPolicies() {}

    public static int manualJournalAdjustmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeManualJournalAdjustment() {
        Policy policy = Retries.defaultPolicy("manual-journal-adjustment");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Counts how many amounts fit in a budget of 8713.0, in order. */
    public static int manualJournalAdjustmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 8713.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a manual journal adjustment code in its canonical MJA- form. */
    public static String normalizeManualJournalAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MJA-")) {
            return clean;
        }
        return String.format("MJA-%s", clean.replace(" ", "-"));
    }
}
