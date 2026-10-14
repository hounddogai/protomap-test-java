package com.acme.finance.taxops.taxreturn.returnpolicy;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LenientTaxReturnLedgerPolicies {
    private LenientTaxReturnLedgerPolicies() {}

    public static String lenientTaxReturnLedgerBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int lenientTaxReturnLedgerSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Puts a lenient tax return ledger code in its canonical LTRL- form. */
    public static String normalizeLenientTaxReturnLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LTRL-")) {
            return clean;
        }
        return String.format("LTRL-%s", clean.replace(" ", "-"));
    }
}
