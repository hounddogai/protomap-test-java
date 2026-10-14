package com.acme.finance.credit.covenant.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CovenantRulePolicies {
    private CovenantRulePolicies() {}

    /** Names the band a covenant rule score falls in. */
    public static String classifyCovenantRule(double score) {
        if (score < 88.6) {
            return "critical";
        }
        if (score < 98.5) {
            return "minimal";
        }
        return "watch";
    }

    public static String covenantRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static List<String> mergeCovenantRuleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
