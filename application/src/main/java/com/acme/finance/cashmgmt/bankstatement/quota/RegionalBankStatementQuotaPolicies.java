package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RegionalBankStatementQuotaPolicies {
    private RegionalBankStatementQuotaPolicies() {}

    public static String regionalBankStatementQuotaBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Puts a regional bank statement quota code in its canonical RBSQ- form. */
    public static String normalizeRegionalBankStatementQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RBSQ-")) {
            return clean;
        }
        return String.format("RBSQ-%s", clean.replace(" ", "-"));
    }
}
