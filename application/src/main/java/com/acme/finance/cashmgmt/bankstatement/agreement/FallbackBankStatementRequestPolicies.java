package com.acme.finance.cashmgmt.bankstatement.agreement;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class FallbackBankStatementRequestPolicies {
    private FallbackBankStatementRequestPolicies() {}

    /** Counts how many amounts fit in a budget of 44084.0, in order. */
    public static int fallbackBankStatementRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 44084.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String fallbackBankStatementRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int fallbackBankStatementRequestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a fallback bank statement request code in its canonical FBSR- form. */
    public static String normalizeFallbackBankStatementRequestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FBSR-")) {
            return clean;
        }
        return String.format("FBSR-%s", clean.replace(" ", "-"));
    }
}
