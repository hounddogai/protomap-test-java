package com.acme.finance.taxops.taxlot.group;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DefaultTaxLotGroupPolicies {
    private DefaultTaxLotGroupPolicies() {}

    public static String defaultTaxLotGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static List<String> mergeDefaultTaxLotGroupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double defaultTaxLotGroupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.61;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a default tax lot group score falls in. */
    public static String classifyDefaultTaxLotGroup(double score) {
        if (score < 4.1) {
            return "medium";
        }
        if (score < 39.6) {
            return "minimal";
        }
        if (score < 78.3) {
            return "high";
        }
        return "low";
    }
}
