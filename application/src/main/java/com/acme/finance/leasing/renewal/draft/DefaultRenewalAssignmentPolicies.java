package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DefaultRenewalAssignmentPolicies {
    private DefaultRenewalAssignmentPolicies() {}

    /** Names the band a default renewal assignment score falls in. */
    public static String classifyDefaultRenewalAssignment(double score) {
        if (score < 48.1) {
            return "ok";
        }
        if (score < 66.4) {
            return "medium";
        }
        return "critical";
    }

    public static List<String> mergeDefaultRenewalAssignmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
