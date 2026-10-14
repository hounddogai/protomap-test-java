package com.acme.finance.revrec.billing.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BillingAssignmentPolicies {
    private BillingAssignmentPolicies() {}

    /** Names the band a billing assignment score falls in. */
    public static String classifyBillingAssignment(double score) {
        if (score < 8.3) {
            return "ok";
        }
        if (score < 16.3) {
            return "low";
        }
        if (score < 66.6) {
            return "elevated";
        }
        if (score < 97.3) {
            return "watch";
        }
        return "medium";
    }

    public static List<String> mergeBillingAssignmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
