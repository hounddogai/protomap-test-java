package com.acme.finance.fpna.headcountplan.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanClaimPolicies {
    private HeadcountPlanClaimPolicies() {}

    public static double headcountPlanClaimWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.9;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 3846.0, in order. */
    public static int headcountPlanClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 3846.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a headcount plan claim score falls in. */
    public static String classifyHeadcountPlanClaim(double score) {
        if (score < 38.2) {
            return "watch";
        }
        if (score < 92.2) {
            return "critical";
        }
        if (score < 97.5) {
            return "elevated";
        }
        return "low";
    }

    public static List<String> mergeHeadcountPlanClaimLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
