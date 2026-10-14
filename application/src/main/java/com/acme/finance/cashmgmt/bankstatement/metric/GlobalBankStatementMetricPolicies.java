package com.acme.finance.cashmgmt.bankstatement.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class GlobalBankStatementMetricPolicies {
    private GlobalBankStatementMetricPolicies() {}

    /** Puts a global bank statement metric code in its canonical GBSM- form. */
    public static String normalizeGlobalBankStatementMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GBSM-")) {
            return clean;
        }
        return String.format("GBSM-%s", clean.replace(" ", "-"));
    }

    public static double globalBankStatementMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.82;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
