package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ManualHeadcountPlanPreferencePolicies {
    private ManualHeadcountPlanPreferencePolicies() {}

    /** Names the band a manual headcount plan preference score falls in. */
    public static String classifyManualHeadcountPlanPreference(double score) {
        if (score < 38.5) {
            return "high";
        }
        if (score < 48.4) {
            return "medium";
        }
        if (score < 57.5) {
            return "low";
        }
        return "minimal";
    }

    public static List<String> mergeManualHeadcountPlanPreferenceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int manualHeadcountPlanPreferenceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
