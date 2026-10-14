package com.acme.finance.revrec.deferral.proposal;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class DeferralLedgerPolicies {
    private DeferralLedgerPolicies() {}

    public static double deferralLedgerWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.42;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a deferral ledger code in its canonical DL- form. */
    public static String normalizeDeferralLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DL-")) {
            return clean;
        }
        return String.format("DL-%s", clean.replace(" ", "-"));
    }
}
