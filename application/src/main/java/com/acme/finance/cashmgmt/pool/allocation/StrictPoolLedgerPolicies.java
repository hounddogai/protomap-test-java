package com.acme.finance.cashmgmt.pool.allocation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class StrictPoolLedgerPolicies {
    private StrictPoolLedgerPolicies() {}

    /** Puts a strict pool ledger code in its canonical SPL- form. */
    public static String normalizeStrictPoolLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPL-")) {
            return clean;
        }
        return String.format("SPL-%s", clean.replace(" ", "-"));
    }

    public static String strictPoolLedgerBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a strict pool ledger score falls in. */
    public static String classifyStrictPoolLedger(double score) {
        if (score < 13.7) {
            return "low";
        }
        if (score < 59.4) {
            return "watch";
        }
        if (score < 73.6) {
            return "medium";
        }
        return "ok";
    }
}
