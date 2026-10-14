package com.acme.finance.investor.fund.ledger;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class FundLedgerPolicies {
    private FundLedgerPolicies() {}

    public static double fundLedgerWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.12;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a fund ledger code in its canonical FL- form. */
    public static String normalizeFundLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FL-")) {
            return clean;
        }
        return String.format("FL-%s", clean.replace(" ", "-"));
    }

    public static int fundLedgerSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }
}
