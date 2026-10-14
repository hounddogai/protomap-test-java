package com.acme.finance.cashmgmt.cashposition.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LenientCashPositionScorePolicies {
    private LenientCashPositionScorePolicies() {}

    /** Names the band a lenient cash position score score falls in. */
    public static String classifyLenientCashPositionScore(double score) {
        if (score < 18.3) {
            return "elevated";
        }
        if (score < 38.7) {
            return "critical";
        }
        return "low";
    }

    /** Counts how many amounts fit in a budget of 1943.0, in order. */
    public static int lenientCashPositionScoreBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 1943.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeLenientCashPositionScoreLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
