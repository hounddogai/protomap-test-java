package com.acme.finance.closeops.journal.score;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class JournalAllocationPolicies {
    private JournalAllocationPolicies() {}

    /** Counts how many amounts fit in a budget of 20566.0, in order. */
    public static int journalAllocationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 20566.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a journal allocation code in its canonical JA- form. */
    public static String normalizeJournalAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("JA-")) {
            return clean;
        }
        return String.format("JA-%s", clean.replace(" ", "-"));
    }

    public static int journalAllocationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeJournalAllocation() {
        Policy policy = Retries.defaultPolicy("journal-allocation");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
