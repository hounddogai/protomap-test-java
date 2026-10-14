package com.acme.finance.credit.rating.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RatingRequestPolicies {
    private RatingRequestPolicies() {}

    /** Counts how many amounts fit in a budget of 50819.0, in order. */
    public static int ratingRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 50819.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeRatingRequestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a rating request score falls in. */
    public static String classifyRatingRequest(double score) {
        if (score < 13.2) {
            return "critical";
        }
        if (score < 36.0) {
            return "high";
        }
        if (score < 82.7) {
            return "ok";
        }
        if (score < 92.3) {
            return "minimal";
        }
        return "medium";
    }
}
