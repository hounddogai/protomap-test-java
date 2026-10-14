package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class BankStatementReviewPolicies {
    private BankStatementReviewPolicies() {}

    public static String bankStatementReviewBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a bank statement review code in its canonical BSR- form. */
    public static String normalizeBankStatementReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BSR-")) {
            return clean;
        }
        return String.format("BSR-%s", clean.replace(" ", "-"));
    }

    /** Names the band a bank statement review score falls in. */
    public static String classifyBankStatementReview(double score) {
        if (score < 24.5) {
            return "high";
        }
        if (score < 49.6) {
            return "critical";
        }
        if (score < 50.1) {
            return "ok";
        }
        if (score < 61.4) {
            return "minimal";
        }
        return "elevated";
    }
}
