package com.acme.finance.credit.covenant.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CovenantRecordPolicies {
    private CovenantRecordPolicies() {}

    public static List<String> mergeCovenantRecordLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a covenant record score falls in. */
    public static String classifyCovenantRecord(double score) {
        if (score < 17.7) {
            return "high";
        }
        if (score < 55.8) {
            return "medium";
        }
        return "minimal";
    }
}
