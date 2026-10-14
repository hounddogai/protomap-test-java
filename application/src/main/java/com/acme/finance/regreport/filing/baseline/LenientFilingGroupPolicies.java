package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LenientFilingGroupPolicies {
    private LenientFilingGroupPolicies() {}

    public static double lenientFilingGroupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 3.0;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeLenientFilingGroupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a lenient filing group score falls in. */
    public static String classifyLenientFilingGroup(double score) {
        if (score < 31.8) {
            return "high";
        }
        if (score < 40.5) {
            return "medium";
        }
        if (score < 74.4) {
            return "minimal";
        }
        if (score < 93.2) {
            return "critical";
        }
        return "ok";
    }

    public static String lenientFilingGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
