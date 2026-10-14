package com.acme.finance.taxops.taxreturn.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RegionalTaxReturnScorePolicies {
    private RegionalTaxReturnScorePolicies() {}

    /** Names the band a regional tax return score score falls in. */
    public static String classifyRegionalTaxReturnScore(double score) {
        if (score < 14.0) {
            return "high";
        }
        if (score < 18.0) {
            return "elevated";
        }
        if (score < 43.6) {
            return "medium";
        }
        return "critical";
    }

    public static List<String> mergeRegionalTaxReturnScoreLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
