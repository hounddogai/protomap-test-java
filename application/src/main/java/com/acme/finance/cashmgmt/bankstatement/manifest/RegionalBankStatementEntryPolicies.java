package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RegionalBankStatementEntryPolicies {
    private RegionalBankStatementEntryPolicies() {}

    public static String regionalBankStatementEntryBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static int regionalBankStatementEntrySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Puts a regional bank statement entry code in its canonical RBSE- form. */
    public static String normalizeRegionalBankStatementEntryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RBSE-")) {
            return clean;
        }
        return String.format("RBSE-%s", clean.replace(" ", "-"));
    }
}
