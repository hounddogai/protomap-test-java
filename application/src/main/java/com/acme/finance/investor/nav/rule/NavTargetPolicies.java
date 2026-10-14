package com.acme.finance.investor.nav.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class NavTargetPolicies {
    private NavTargetPolicies() {}

    /** Counts how many amounts fit in a budget of 280.0, in order. */
    public static int navTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 280.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double navTargetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.89;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeNavTargetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a nav target score falls in. */
    public static String classifyNavTarget(double score) {
        if (score < 18.1) {
            return "ok";
        }
        if (score < 34.0) {
            return "watch";
        }
        if (score < 78.9) {
            return "medium";
        }
        if (score < 91.8) {
            return "minimal";
        }
        return "high";
    }
}
