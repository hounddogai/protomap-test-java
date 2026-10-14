package com.acme.finance.spendctl.purchasecard.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardPreferencePolicies {
    private PurchaseCardPreferencePolicies() {}

    public static List<String> mergePurchaseCardPreferenceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a purchase card preference score falls in. */
    public static String classifyPurchaseCardPreference(double score) {
        if (score < 38.6) {
            return "watch";
        }
        if (score < 62.0) {
            return "medium";
        }
        if (score < 77.6) {
            return "ok";
        }
        return "low";
    }

    public static int purchaseCardPreferenceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }
}
