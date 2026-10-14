package com.acme.finance.spendctl.purchasecard.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RegionalPurchaseCardMilestonePolicies {
    private RegionalPurchaseCardMilestonePolicies() {}

    /** Names the band a regional purchase card milestone score falls in. */
    public static String classifyRegionalPurchaseCardMilestone(double score) {
        if (score < 35.3) {
            return "medium";
        }
        if (score < 47.9) {
            return "critical";
        }
        if (score < 62.3) {
            return "minimal";
        }
        if (score < 75.1) {
            return "ok";
        }
        return "watch";
    }

    public static double regionalPurchaseCardMilestoneWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.69;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeRegionalPurchaseCardMilestoneLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 33336.0, in order. */
    public static int regionalPurchaseCardMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 33336.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
