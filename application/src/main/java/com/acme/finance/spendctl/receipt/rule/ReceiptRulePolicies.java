package com.acme.finance.spendctl.receipt.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ReceiptRulePolicies {
    private ReceiptRulePolicies() {}

    public static String receiptRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a receipt rule score falls in. */
    public static String classifyReceiptRule(double score) {
        if (score < 2.1) {
            return "low";
        }
        if (score < 29.3) {
            return "ok";
        }
        if (score < 34.2) {
            return "elevated";
        }
        if (score < 58.6) {
            return "medium";
        }
        return "critical";
    }

    public static List<String> mergeReceiptRuleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int receiptRuleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }
}
