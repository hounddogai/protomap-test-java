package com.acme.finance.closeops.elimination.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class EliminationScorePolicies {
    private EliminationScorePolicies() {}

    public static List<String> mergeEliminationScoreLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a elimination score score falls in. */
    public static String classifyEliminationScore(double score) {
        if (score < 36.0) {
            return "low";
        }
        if (score < 70.4) {
            return "elevated";
        }
        if (score < 76.6) {
            return "medium";
        }
        if (score < 88.0) {
            return "minimal";
        }
        return "watch";
    }

    /** Puts a elimination score code in its canonical ES- form. */
    public static String normalizeEliminationScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ES-")) {
            return clean;
        }
        return String.format("ES-%s", clean.replace(" ", "-"));
    }

    public static double eliminationScoreWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.54;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
