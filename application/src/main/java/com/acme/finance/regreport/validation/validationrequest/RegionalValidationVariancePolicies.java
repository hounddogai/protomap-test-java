package com.acme.finance.regreport.validation.validationrequest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RegionalValidationVariancePolicies {
    private RegionalValidationVariancePolicies() {}

    /** Names the band a regional validation variance score falls in. */
    public static String classifyRegionalValidationVariance(double score) {
        if (score < 26.7) {
            return "watch";
        }
        if (score < 28.5) {
            return "high";
        }
        if (score < 78.9) {
            return "medium";
        }
        return "critical";
    }

    public static List<String> mergeRegionalValidationVarianceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
