package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class BankStatementSnapshotPolicies {
    private BankStatementSnapshotPolicies() {}

    /** Counts how many amounts fit in a budget of 40803.0, in order. */
    public static int bankStatementSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 40803.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a bank statement snapshot code in its canonical BSS- form. */
    public static String normalizeBankStatementSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BSS-")) {
            return clean;
        }
        return String.format("BSS-%s", clean.replace(" ", "-"));
    }

    public static String bankStatementSnapshotBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
