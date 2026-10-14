package com.acme.finance.revrec.standaloneprice.pricequota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryStandalonePriceReviewPolicies {
    private PrimaryStandalonePriceReviewPolicies() {}

    /** Counts how many amounts fit in a budget of 47636.0, in order. */
    public static int primaryStandalonePriceReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 47636.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergePrimaryStandalonePriceReviewLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a primary standalone price review score falls in. */
    public static String classifyPrimaryStandalonePriceReview(double score) {
        if (score < 28.6) {
            return "elevated";
        }
        if (score < 33.2) {
            return "high";
        }
        return "ok";
    }

    public static double primaryStandalonePriceReviewWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.21;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
