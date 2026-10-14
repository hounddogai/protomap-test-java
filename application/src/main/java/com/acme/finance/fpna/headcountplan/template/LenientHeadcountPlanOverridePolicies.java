package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LenientHeadcountPlanOverridePolicies {
    private LenientHeadcountPlanOverridePolicies() {}

    public static List<String> mergeLenientHeadcountPlanOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a lenient headcount plan override score falls in. */
    public static String classifyLenientHeadcountPlanOverride(double score) {
        if (score < 2.1) {
            return "low";
        }
        if (score < 10.5) {
            return "watch";
        }
        if (score < 48.4) {
            return "high";
        }
        return "minimal";
    }
}
