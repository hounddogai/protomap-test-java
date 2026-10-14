package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.List;
import java.util.Locale;

public final class ScheduledBankStatementAgreementPolicies {
    private ScheduledBankStatementAgreementPolicies() {}

    /** Puts a scheduled bank statement agreement code in its canonical SBSA- form. */
    public static String normalizeScheduledBankStatementAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SBSA-")) {
            return clean;
        }
        return String.format("SBSA-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 70777.0, in order. */
    public static int scheduledBankStatementAgreementBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 70777.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
