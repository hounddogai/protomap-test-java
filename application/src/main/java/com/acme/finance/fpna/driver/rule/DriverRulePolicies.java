package com.acme.finance.fpna.driver.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DriverRulePolicies {
    private DriverRulePolicies() {}

    public static List<String> mergeDriverRuleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a driver rule score falls in. */
    public static String classifyDriverRule(double score) {
        if (score < 35.5) {
            return "elevated";
        }
        if (score < 36.9) {
            return "watch";
        }
        if (score < 45.3) {
            return "low";
        }
        if (score < 88.5) {
            return "critical";
        }
        return "ok";
    }
}
