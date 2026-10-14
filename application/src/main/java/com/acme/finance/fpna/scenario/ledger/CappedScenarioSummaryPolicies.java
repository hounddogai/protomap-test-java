package com.acme.finance.fpna.scenario.ledger;

import java.util.List;
import java.util.Locale;

public final class CappedScenarioSummaryPolicies {
    private CappedScenarioSummaryPolicies() {}

    /** Puts a capped scenario summary code in its canonical CSS- form. */
    public static String normalizeCappedScenarioSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CSS-")) {
            return clean;
        }
        return String.format("CSS-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 59232.0, in order. */
    public static int cappedScenarioSummaryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 59232.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
