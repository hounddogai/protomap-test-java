package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CreditLineLedgerPolicies {
    private CreditLineLedgerPolicies() {}

    public static int creditLineLedgerSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    public static String creditLineLedgerBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Names the band a credit line ledger score falls in. */
    public static String classifyCreditLineLedger(double score) {
        if (score < 49.5) {
            return "elevated";
        }
        if (score < 73.3) {
            return "low";
        }
        if (score < 88.1) {
            return "minimal";
        }
        if (score < 99.9) {
            return "high";
        }
        return "ok";
    }

    /** Puts a credit line ledger code in its canonical CLL- form. */
    public static String normalizeCreditLineLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CLL-")) {
            return clean;
        }
        return String.format("CLL-%s", clean.replace(" ", "-"));
    }
}
