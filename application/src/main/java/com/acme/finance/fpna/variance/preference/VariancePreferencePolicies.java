package com.acme.finance.fpna.variance.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VariancePreferencePolicies {
    private VariancePreferencePolicies() {}

    /** Counts how many amounts fit in a budget of 6973.0, in order. */
    public static int variancePreferenceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 6973.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a variance preference score falls in. */
    public static String classifyVariancePreference(double score) {
        if (score < 10.1) {
            return "high";
        }
        if (score < 39.0) {
            return "low";
        }
        if (score < 92.7) {
            return "watch";
        }
        if (score < 98.1) {
            return "minimal";
        }
        return "medium";
    }

    public static List<String> mergeVariancePreferenceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a variance preference code in its canonical VP- form. */
    public static String normalizeVariancePreferenceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VP-")) {
            return clean;
        }
        return String.format("VP-%s", clean.replace(" ", "-"));
    }
}
