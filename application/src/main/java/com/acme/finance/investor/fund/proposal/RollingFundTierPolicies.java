package com.acme.finance.investor.fund.proposal;

import java.util.List;
import java.util.Locale;

public final class RollingFundTierPolicies {
    private RollingFundTierPolicies() {}

    /** Counts how many amounts fit in a budget of 79710.0, in order. */
    public static int rollingFundTierBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 79710.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a rolling fund tier code in its canonical RFT- form. */
    public static String normalizeRollingFundTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RFT-")) {
            return clean;
        }
        return String.format("RFT-%s", clean.replace(" ", "-"));
    }
}
