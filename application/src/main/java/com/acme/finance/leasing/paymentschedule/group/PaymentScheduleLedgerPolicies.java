package com.acme.finance.leasing.paymentschedule.group;

import java.util.Locale;

public final class PaymentScheduleLedgerPolicies {
    private PaymentScheduleLedgerPolicies() {}

    /** Names the band a payment schedule ledger score falls in. */
    public static String classifyPaymentScheduleLedger(double score) {
        if (score < 6.7) {
            return "medium";
        }
        if (score < 64.1) {
            return "watch";
        }
        return "elevated";
    }

    /** Puts a payment schedule ledger code in its canonical PSL- form. */
    public static String normalizePaymentScheduleLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PSL-")) {
            return clean;
        }
        return String.format("PSL-%s", clean.replace(" ", "-"));
    }

    public static int paymentScheduleLedgerSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
