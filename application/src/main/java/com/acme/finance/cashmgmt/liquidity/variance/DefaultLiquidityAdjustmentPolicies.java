package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DefaultLiquidityAdjustmentPolicies {
    private DefaultLiquidityAdjustmentPolicies() {}

    public static List<String> mergeDefaultLiquidityAdjustmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String defaultLiquidityAdjustmentBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Names the band a default liquidity adjustment score falls in. */
    public static String classifyDefaultLiquidityAdjustment(double score) {
        if (score < 13.5) {
            return "medium";
        }
        if (score < 66.6) {
            return "elevated";
        }
        return "watch";
    }

    public static int defaultLiquidityAdjustmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
