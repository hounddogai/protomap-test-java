package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CappedEliminationClaimPolicies {
    private CappedEliminationClaimPolicies() {}

    public static List<String> mergeCappedEliminationClaimLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a capped elimination claim score falls in. */
    public static String classifyCappedEliminationClaim(double score) {
        if (score < 4.5) {
            return "minimal";
        }
        if (score < 28.4) {
            return "critical";
        }
        if (score < 31.2) {
            return "elevated";
        }
        if (score < 75.3) {
            return "ok";
        }
        return "medium";
    }
}
