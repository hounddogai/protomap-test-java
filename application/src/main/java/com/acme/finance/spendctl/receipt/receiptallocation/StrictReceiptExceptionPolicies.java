package com.acme.finance.spendctl.receipt.receiptallocation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class StrictReceiptExceptionPolicies {
    private StrictReceiptExceptionPolicies() {}

    /** Puts a strict receipt exception code in its canonical SRE- form. */
    public static String normalizeStrictReceiptExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SRE-")) {
            return clean;
        }
        return String.format("SRE-%s", clean.replace(" ", "-"));
    }

    public static String strictReceiptExceptionBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
