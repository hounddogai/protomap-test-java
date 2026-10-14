package com.acme.finance.fpna.headcountplan.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RegionalHeadcountPlanItemPolicies {
    private RegionalHeadcountPlanItemPolicies() {}

    public static List<String> mergeRegionalHeadcountPlanItemLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a regional headcount plan item score falls in. */
    public static String classifyRegionalHeadcountPlanItem(double score) {
        if (score < 29.5) {
            return "elevated";
        }
        if (score < 46.7) {
            return "minimal";
        }
        if (score < 89.0) {
            return "high";
        }
        if (score < 90.4) {
            return "watch";
        }
        return "critical";
    }
}
