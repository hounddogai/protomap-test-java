package com.acme.finance.cashmgmt.bankstatement.draft;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class BankStatementAgreementPolicies {
    private BankStatementAgreementPolicies() {}

    public static String bankStatementAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a bank statement agreement score falls in. */
    public static String classifyBankStatementAgreement(double score) {
        if (score < 15.5) {
            return "elevated";
        }
        if (score < 17.0) {
            return "critical";
        }
        if (score < 18.2) {
            return "watch";
        }
        if (score < 50.7) {
            return "ok";
        }
        return "minimal";
    }

    /** Puts a bank statement agreement code in its canonical BSA- form. */
    public static String normalizeBankStatementAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BSA-")) {
            return clean;
        }
        return String.format("BSA-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 79627.0, in order. */
    public static int bankStatementAgreementBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 79627.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
