package com.acme.finance.spendctl.receipt.agreement;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ScheduledReceiptAgreementPolicies {
    private ScheduledReceiptAgreementPolicies() {}

    public static String scheduledReceiptAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a scheduled receipt agreement code in its canonical SRA- form. */
    public static String normalizeScheduledReceiptAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SRA-")) {
            return clean;
        }
        return String.format("SRA-%s", clean.replace(" ", "-"));
    }
}
