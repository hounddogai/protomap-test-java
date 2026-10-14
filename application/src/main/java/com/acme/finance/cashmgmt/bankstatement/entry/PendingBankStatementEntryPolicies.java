package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.List;
import java.util.Locale;

public final class PendingBankStatementEntryPolicies {
    private PendingBankStatementEntryPolicies() {}

    /** Counts how many amounts fit in a budget of 98805.0, in order. */
    public static int pendingBankStatementEntryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 98805.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a pending bank statement entry code in its canonical PBSE- form. */
    public static String normalizePendingBankStatementEntryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PBSE-")) {
            return clean;
        }
        return String.format("PBSE-%s", clean.replace(" ", "-"));
    }
}
