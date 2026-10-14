package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class BankStatementQuotaPolicies {
    private BankStatementQuotaPolicies() {}

    /** Puts a bank statement quota code in its canonical BSQ- form. */
    public static String normalizeBankStatementQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BSQ-")) {
            return clean;
        }
        return String.format("BSQ-%s", clean.replace(" ", "-"));
    }

    public static String bankStatementQuotaBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Counts how many amounts fit in a budget of 76024.0, in order. */
    public static int bankStatementQuotaBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 76024.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
