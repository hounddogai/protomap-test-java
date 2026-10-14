package com.acme.finance.credit.covenant.claim;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CovenantClaimPolicies {
    private CovenantClaimPolicies() {}

    public static String covenantClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a covenant claim code in its canonical CC- form. */
    public static String normalizeCovenantClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CC-")) {
            return clean;
        }
        return String.format("CC-%s", clean.replace(" ", "-"));
    }
}
