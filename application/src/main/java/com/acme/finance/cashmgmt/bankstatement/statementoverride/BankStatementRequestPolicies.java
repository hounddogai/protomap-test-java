package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.List;
import java.util.Locale;

public final class BankStatementRequestPolicies {
    private BankStatementRequestPolicies() {}

    /** Names the band a bank statement request score falls in. */
    public static String classifyBankStatementRequest(double score) {
        if (score < 5.7) {
            return "ok";
        }
        if (score < 34.7) {
            return "critical";
        }
        if (score < 75.7) {
            return "minimal";
        }
        return "watch";
    }

    /** Puts a bank statement request code in its canonical BSR- form. */
    public static String normalizeBankStatementRequestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BSR-")) {
            return clean;
        }
        return String.format("BSR-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 47915.0, in order. */
    public static int bankStatementRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 47915.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int bankStatementRequestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
