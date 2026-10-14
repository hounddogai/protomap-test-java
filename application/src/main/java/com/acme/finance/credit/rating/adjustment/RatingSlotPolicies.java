package com.acme.finance.credit.rating.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingSlotPolicies {
    private RatingSlotPolicies() {}

    public static List<String> mergeRatingSlotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a rating slot score falls in. */
    public static String classifyRatingSlot(double score) {
        if (score < 35.2) {
            return "elevated";
        }
        if (score < 37.9) {
            return "ok";
        }
        if (score < 91.2) {
            return "low";
        }
        if (score < 97.4) {
            return "minimal";
        }
        return "medium";
    }

    /** Counts how many amounts fit in a budget of 68160.0, in order. */
    public static int ratingSlotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 68160.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a rating slot code in its canonical RS- form. */
    public static String normalizeRatingSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RS-")) {
            return clean;
        }
        return String.format("RS-%s", clean.replace(" ", "-"));
    }
}
