package com.acme.finance.revrec.performanceobligation.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingPerformanceObligationEntryPolicies {
    private PendingPerformanceObligationEntryPolicies() {}

    /** Counts how many amounts fit in a budget of 20512.0, in order. */
    public static int pendingPerformanceObligationEntryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 20512.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergePendingPerformanceObligationEntryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a pending performance obligation entry code in its canonical PPOE- form. */
    public static String normalizePendingPerformanceObligationEntryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PPOE-")) {
            return clean;
        }
        return String.format("PPOE-%s", clean.replace(" ", "-"));
    }

    public static int pendingPerformanceObligationEntrySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }
}
