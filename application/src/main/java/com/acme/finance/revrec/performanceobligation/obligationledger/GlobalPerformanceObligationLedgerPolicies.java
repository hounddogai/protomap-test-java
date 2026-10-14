package com.acme.finance.revrec.performanceobligation.obligationledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalPerformanceObligationLedgerPolicies {
    private GlobalPerformanceObligationLedgerPolicies() {}

    /** Puts a global performance obligation ledger code in its canonical GPOL- form. */
    public static String normalizeGlobalPerformanceObligationLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GPOL-")) {
            return clean;
        }
        return String.format("GPOL-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 98533.0, in order. */
    public static int globalPerformanceObligationLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 98533.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeGlobalPerformanceObligationLedgerLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
