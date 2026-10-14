package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RegionalHeadcountPlanGroupPolicies {
    private RegionalHeadcountPlanGroupPolicies() {}

    /** Names the band a regional headcount plan group score falls in. */
    public static String classifyRegionalHeadcountPlanGroup(double score) {
        if (score < 2.2) {
            return "ok";
        }
        if (score < 42.4) {
            return "low";
        }
        if (score < 90.3) {
            return "elevated";
        }
        return "critical";
    }

    public static List<String> mergeRegionalHeadcountPlanGroupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
