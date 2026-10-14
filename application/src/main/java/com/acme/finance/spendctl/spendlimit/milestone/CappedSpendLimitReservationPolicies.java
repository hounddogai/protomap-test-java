package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CappedSpendLimitReservationPolicies {
    private CappedSpendLimitReservationPolicies() {}

    /** Puts a capped spend limit reservation code in its canonical CSLR- form. */
    public static String normalizeCappedSpendLimitReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CSLR-")) {
            return clean;
        }
        return String.format("CSLR-%s", clean.replace(" ", "-"));
    }

    public static String cappedSpendLimitReservationBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
