package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class BankStatementAuditPolicies {
    private BankStatementAuditPolicies() {}

    /** Names the band a bank statement audit score falls in. */
    public static String classifyBankStatementAudit(double score) {
        if (score < 21.7) {
            return "ok";
        }
        if (score < 57.8) {
            return "watch";
        }
        if (score < 68.0) {
            return "elevated";
        }
        return "low";
    }

    /** Puts a bank statement audit code in its canonical BSA- form. */
    public static String normalizeBankStatementAuditCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BSA-")) {
            return clean;
        }
        return String.format("BSA-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 70054.0, in order. */
    public static int bankStatementAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 70054.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double bankStatementAuditWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.71;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
