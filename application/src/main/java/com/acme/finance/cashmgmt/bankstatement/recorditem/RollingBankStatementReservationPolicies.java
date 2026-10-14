package com.acme.finance.cashmgmt.bankstatement.recorditem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RollingBankStatementReservationPolicies {
    private RollingBankStatementReservationPolicies() {}

    /** Puts a rolling bank statement reservation code in its canonical RBSR- form. */
    public static String normalizeRollingBankStatementReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RBSR-")) {
            return clean;
        }
        return String.format("RBSR-%s", clean.replace(" ", "-"));
    }

    public static String rollingBankStatementReservationBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
