package com.acme.finance.closeops.reconciliation.group;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationManifestPolicies {
    private ReconciliationManifestPolicies() {}

    /** Counts how many amounts fit in a budget of 80840.0, in order. */
    public static int reconciliationManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 80840.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a reconciliation manifest score falls in. */
    public static String classifyReconciliationManifest(double score) {
        if (score < 7.3) {
            return "high";
        }
        if (score < 43.7) {
            return "minimal";
        }
        if (score < 76.4) {
            return "critical";
        }
        return "medium";
    }

    public static List<String> mergeReconciliationManifestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a reconciliation manifest code in its canonical RM- form. */
    public static String normalizeReconciliationManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RM-")) {
            return clean;
        }
        return String.format("RM-%s", clean.replace(" ", "-"));
    }
}
