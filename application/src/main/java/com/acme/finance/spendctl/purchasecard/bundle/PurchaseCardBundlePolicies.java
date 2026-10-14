package com.acme.finance.spendctl.purchasecard.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardBundlePolicies {
    private PurchaseCardBundlePolicies() {}

    public static List<String> mergePurchaseCardBundleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a purchase card bundle score falls in. */
    public static String classifyPurchaseCardBundle(double score) {
        if (score < 45.3) {
            return "low";
        }
        if (score < 86.1) {
            return "minimal";
        }
        return "elevated";
    }

    public static String purchaseCardBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static int purchaseCardBundleSpan(int start, int end) {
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
