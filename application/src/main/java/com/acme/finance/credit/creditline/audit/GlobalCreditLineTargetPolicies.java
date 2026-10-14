package com.acme.finance.credit.creditline.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class GlobalCreditLineTargetPolicies {
    private GlobalCreditLineTargetPolicies() {}

    /** Names the band a global credit line target score falls in. */
    public static String classifyGlobalCreditLineTarget(double score) {
        if (score < 5.2) {
            return "low";
        }
        if (score < 9.8) {
            return "watch";
        }
        if (score < 28.1) {
            return "elevated";
        }
        if (score < 67.4) {
            return "high";
        }
        return "minimal";
    }

    public static List<String> mergeGlobalCreditLineTargetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
