package com.acme.finance.credit.rating.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RatingWindowPolicies {
    private RatingWindowPolicies() {}

    /** Names the band a rating window score falls in. */
    public static String classifyRatingWindow(double score) {
        if (score < 8.0) {
            return "high";
        }
        if (score < 18.6) {
            return "watch";
        }
        if (score < 86.8) {
            return "low";
        }
        return "minimal";
    }

    public static List<String> mergeRatingWindowLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
