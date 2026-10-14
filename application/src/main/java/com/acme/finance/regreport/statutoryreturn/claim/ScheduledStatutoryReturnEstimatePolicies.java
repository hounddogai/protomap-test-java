package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledStatutoryReturnEstimatePolicies {
    private ScheduledStatutoryReturnEstimatePolicies() {}

    /** Names the band a scheduled statutory return estimate score falls in. */
    public static String classifyScheduledStatutoryReturnEstimate(double score) {
        if (score < 15.3) {
            return "critical";
        }
        if (score < 26.4) {
            return "ok";
        }
        if (score < 38.4) {
            return "elevated";
        }
        if (score < 98.6) {
            return "high";
        }
        return "medium";
    }

    public static List<String> mergeScheduledStatutoryReturnEstimateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
