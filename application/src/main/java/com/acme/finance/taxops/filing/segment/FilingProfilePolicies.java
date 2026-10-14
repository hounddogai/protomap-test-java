package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class FilingProfilePolicies {
    private FilingProfilePolicies() {}

    public static List<String> mergeFilingProfileLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a filing profile score falls in. */
    public static String classifyFilingProfile(double score) {
        if (score < 21.9) {
            return "ok";
        }
        if (score < 94.3) {
            return "critical";
        }
        if (score < 99.9) {
            return "high";
        }
        return "watch";
    }

    public static double filingProfileWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.04;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
