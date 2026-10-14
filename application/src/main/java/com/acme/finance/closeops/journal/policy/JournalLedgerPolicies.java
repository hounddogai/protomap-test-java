package com.acme.finance.closeops.journal.policy;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class JournalLedgerPolicies {
    private JournalLedgerPolicies() {}

    /** Counts how many amounts fit in a budget of 88619.0, in order. */
    public static int journalLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 88619.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a journal ledger score falls in. */
    public static String classifyJournalLedger(double score) {
        if (score < 35.6) {
            return "medium";
        }
        if (score < 45.1) {
            return "ok";
        }
        return "elevated";
    }

    public static int journalLedgerSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    public static double journalLedgerWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.25;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
