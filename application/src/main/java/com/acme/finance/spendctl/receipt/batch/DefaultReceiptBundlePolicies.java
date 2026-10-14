package com.acme.finance.spendctl.receipt.batch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DefaultReceiptBundlePolicies {
    private DefaultReceiptBundlePolicies() {}

    public static String defaultReceiptBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static double defaultReceiptBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.31;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeDefaultReceiptBundleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a default receipt bundle score falls in. */
    public static String classifyDefaultReceiptBundle(double score) {
        if (score < 4.9) {
            return "ok";
        }
        if (score < 87.4) {
            return "minimal";
        }
        return "low";
    }
}
