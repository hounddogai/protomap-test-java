package com.acme.finance.cashmgmt.liquidity.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CappedLiquidityRollupPolicies {
    private CappedLiquidityRollupPolicies() {}

    public static List<String> mergeCappedLiquidityRollupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String cappedLiquidityRollupBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Names the band a capped liquidity rollup score falls in. */
    public static String classifyCappedLiquidityRollup(double score) {
        if (score < 11.1) {
            return "medium";
        }
        if (score < 28.8) {
            return "elevated";
        }
        if (score < 76.5) {
            return "ok";
        }
        return "critical";
    }
}
