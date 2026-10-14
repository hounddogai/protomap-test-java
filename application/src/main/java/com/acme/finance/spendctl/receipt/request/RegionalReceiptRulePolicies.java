package com.acme.finance.spendctl.receipt.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RegionalReceiptRulePolicies {
    private RegionalReceiptRulePolicies() {}

    /** Names the band a regional receipt rule score falls in. */
    public static String classifyRegionalReceiptRule(double score) {
        if (score < 58.9) {
            return "watch";
        }
        if (score < 79.1) {
            return "elevated";
        }
        if (score < 84.7) {
            return "ok";
        }
        return "medium";
    }

    public static double regionalReceiptRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.43;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeRegionalReceiptRuleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
