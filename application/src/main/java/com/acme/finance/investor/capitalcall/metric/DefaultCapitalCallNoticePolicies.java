package com.acme.finance.investor.capitalcall.metric;

import java.util.List;
import java.util.Locale;

public final class DefaultCapitalCallNoticePolicies {
    private DefaultCapitalCallNoticePolicies() {}

    /** Puts a default capital call notice code in its canonical DCCN- form. */
    public static String normalizeDefaultCapitalCallNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DCCN-")) {
            return clean;
        }
        return String.format("DCCN-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 97321.0, in order. */
    public static int defaultCapitalCallNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 97321.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int defaultCapitalCallNoticeSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
