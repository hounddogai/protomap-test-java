package com.acme.finance.regreport.filing.filingcheckpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CappedFilingAssignmentPolicies {
    private CappedFilingAssignmentPolicies() {}

    public static List<String> mergeCappedFilingAssignmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String cappedFilingAssignmentBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a capped filing assignment score falls in. */
    public static String classifyCappedFilingAssignment(double score) {
        if (score < 33.3) {
            return "ok";
        }
        if (score < 47.9) {
            return "medium";
        }
        if (score < 72.2) {
            return "elevated";
        }
        if (score < 84.5) {
            return "critical";
        }
        return "high";
    }
}
