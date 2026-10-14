package com.acme.finance.spendctl.purchasecard.schedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardMappingPolicies {
    private PurchaseCardMappingPolicies() {}

    public static List<String> mergePurchaseCardMappingLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a purchase card mapping score falls in. */
    public static String classifyPurchaseCardMapping(double score) {
        if (score < 82.2) {
            return "watch";
        }
        if (score < 83.6) {
            return "high";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 92623.0, in order. */
    public static int purchaseCardMappingBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 92623.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
