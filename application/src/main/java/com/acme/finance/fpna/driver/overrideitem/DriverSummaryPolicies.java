package com.acme.finance.fpna.driver.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DriverSummaryPolicies {
    private DriverSummaryPolicies() {}

    public static List<String> mergeDriverSummaryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a driver summary score falls in. */
    public static String classifyDriverSummary(double score) {
        if (score < 6.7) {
            return "medium";
        }
        if (score < 68.1) {
            return "elevated";
        }
        return "high";
    }
}
