package com.acme.finance.taxops.filing.allocation;

import java.util.List;
import java.util.Locale;

public final class FilingNoticePolicies {
    private FilingNoticePolicies() {}

    /** Puts a filing notice code in its canonical FN- form. */
    public static String normalizeFilingNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FN-")) {
            return clean;
        }
        return String.format("FN-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 19430.0, in order. */
    public static int filingNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 19430.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int filingNoticeSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
