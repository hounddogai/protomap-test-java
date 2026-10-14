package com.acme.finance.regreport.filing.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingVariancePolicies {
    private FilingVariancePolicies() {}

    public static List<String> mergeFilingVarianceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 72943.0, in order. */
    public static int filingVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 72943.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a filing variance code in its canonical FV- form. */
    public static String normalizeFilingVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FV-")) {
            return clean;
        }
        return String.format("FV-%s", clean.replace(" ", "-"));
    }

    /** Names the band a filing variance score falls in. */
    public static String classifyFilingVariance(double score) {
        if (score < 24.0) {
            return "low";
        }
        if (score < 46.8) {
            return "minimal";
        }
        return "watch";
    }
}
