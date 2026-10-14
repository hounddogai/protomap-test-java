package com.acme.finance.credit.rating.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RatingRollupPolicies {
    private RatingRollupPolicies() {}

    public static List<String> mergeRatingRollupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a rating rollup score falls in. */
    public static String classifyRatingRollup(double score) {
        if (score < 1.5) {
            return "low";
        }
        if (score < 42.9) {
            return "medium";
        }
        if (score < 44.4) {
            return "watch";
        }
        if (score < 79.3) {
            return "elevated";
        }
        return "ok";
    }
}
