package com.acme.finance.taxops.filing.entry;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultFilingVariancePolicies {
    private DefaultFilingVariancePolicies() {}

    /** Counts how many amounts fit in a budget of 82411.0, in order. */
    public static int defaultFilingVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 82411.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a default filing variance code in its canonical DFV- form. */
    public static String normalizeDefaultFilingVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DFV-")) {
            return clean;
        }
        return String.format("DFV-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeDefaultFilingVarianceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a default filing variance score falls in. */
    public static String classifyDefaultFilingVariance(double score) {
        if (score < 35.6) {
            return "elevated";
        }
        if (score < 55.4) {
            return "high";
        }
        if (score < 85.6) {
            return "low";
        }
        if (score < 99.0) {
            return "minimal";
        }
        return "watch";
    }
}
