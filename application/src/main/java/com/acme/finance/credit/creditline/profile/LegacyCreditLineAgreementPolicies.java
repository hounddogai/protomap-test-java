package com.acme.finance.credit.creditline.profile;

import java.util.List;
import java.util.Locale;

public final class LegacyCreditLineAgreementPolicies {
    private LegacyCreditLineAgreementPolicies() {}

    public static int legacyCreditLineAgreementSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a legacy credit line agreement code in its canonical LCLA- form. */
    public static String normalizeLegacyCreditLineAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LCLA-")) {
            return clean;
        }
        return String.format("LCLA-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 73525.0, in order. */
    public static int legacyCreditLineAgreementBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 73525.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
