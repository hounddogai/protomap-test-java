package com.acme.finance.spendctl.purchasecard.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardSlotPolicies {
    private PurchaseCardSlotPolicies() {}

    public static String purchaseCardSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Names the band a purchase card slot score falls in. */
    public static String classifyPurchaseCardSlot(double score) {
        if (score < 31.3) {
            return "ok";
        }
        if (score < 36.5) {
            return "elevated";
        }
        if (score < 37.5) {
            return "low";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 87647.0, in order. */
    public static int purchaseCardSlotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 87647.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergePurchaseCardSlotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
