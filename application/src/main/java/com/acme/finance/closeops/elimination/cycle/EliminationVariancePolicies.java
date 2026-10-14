package com.acme.finance.closeops.elimination.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class EliminationVariancePolicies {
    private EliminationVariancePolicies() {}

    public static List<String> mergeEliminationVarianceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a elimination variance code in its canonical EV- form. */
    public static String normalizeEliminationVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("EV-")) {
            return clean;
        }
        return String.format("EV-%s", clean.replace(" ", "-"));
    }

    /** Names the band a elimination variance score falls in. */
    public static String classifyEliminationVariance(double score) {
        if (score < 10.1) {
            return "low";
        }
        if (score < 29.2) {
            return "critical";
        }
        return "medium";
    }

    public static String eliminationVarianceBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
