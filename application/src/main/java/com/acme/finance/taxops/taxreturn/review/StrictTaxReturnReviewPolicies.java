package com.acme.finance.taxops.taxreturn.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class StrictTaxReturnReviewPolicies {
    private StrictTaxReturnReviewPolicies() {}

    public static List<String> mergeStrictTaxReturnReviewLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 87702.0, in order. */
    public static int strictTaxReturnReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 87702.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String strictTaxReturnReviewBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
