package com.acme.finance.spendctl.purchasecard.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardGroupPolicies {
    private PurchaseCardGroupPolicies() {}

    public static double purchaseCardGroupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.12;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergePurchaseCardGroupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a purchase card group score falls in. */
    public static String classifyPurchaseCardGroup(double score) {
        if (score < 22.7) {
            return "medium";
        }
        if (score < 31.2) {
            return "minimal";
        }
        if (score < 76.1) {
            return "low";
        }
        if (score < 81.6) {
            return "critical";
        }
        return "elevated";
    }
}
