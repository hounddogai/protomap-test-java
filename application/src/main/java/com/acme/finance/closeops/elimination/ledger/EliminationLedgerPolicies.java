package com.acme.finance.closeops.elimination.ledger;

import java.util.List;
import java.util.Locale;

public final class EliminationLedgerPolicies {
    private EliminationLedgerPolicies() {}

    /** Names the band a elimination ledger score falls in. */
    public static String classifyEliminationLedger(double score) {
        if (score < 55.7) {
            return "ok";
        }
        if (score < 68.2) {
            return "minimal";
        }
        return "low";
    }

    /** Counts how many amounts fit in a budget of 85667.0, in order. */
    public static int eliminationLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 85667.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a elimination ledger code in its canonical EL- form. */
    public static String normalizeEliminationLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("EL-")) {
            return clean;
        }
        return String.format("EL-%s", clean.replace(" ", "-"));
    }
}
