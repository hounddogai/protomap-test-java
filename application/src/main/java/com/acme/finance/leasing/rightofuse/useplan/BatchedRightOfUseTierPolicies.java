package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedRightOfUseTierPolicies {
    private BatchedRightOfUseTierPolicies() {}

    public static List<String> mergeBatchedRightOfUseTierLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a batched right of use tier code in its canonical BROUT- form. */
    public static String normalizeBatchedRightOfUseTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BROUT-")) {
            return clean;
        }
        return String.format("BROUT-%s", clean.replace(" ", "-"));
    }

    /** Names the band a batched right of use tier score falls in. */
    public static String classifyBatchedRightOfUseTier(double score) {
        if (score < 4.7) {
            return "high";
        }
        if (score < 27.6) {
            return "elevated";
        }
        if (score < 88.2) {
            return "medium";
        }
        return "watch";
    }

    /** Counts how many amounts fit in a budget of 3894.0, in order. */
    public static int batchedRightOfUseTierBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 3894.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
