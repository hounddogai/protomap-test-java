package com.acme.finance.taxops.filing.filingclaim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RollingFilingClaimPolicies {
    private RollingFilingClaimPolicies() {}

    public static double rollingFilingClaimWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.65;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a rolling filing claim score falls in. */
    public static String classifyRollingFilingClaim(double score) {
        if (score < 21.1) {
            return "medium";
        }
        if (score < 25.0) {
            return "minimal";
        }
        if (score < 34.4) {
            return "watch";
        }
        if (score < 57.8) {
            return "high";
        }
        return "ok";
    }

    public static List<String> mergeRollingFilingClaimLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
