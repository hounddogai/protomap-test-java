package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ManualRightOfUseAuditPolicies {
    private ManualRightOfUseAuditPolicies() {}

    public static String manualRightOfUseAuditBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static double manualRightOfUseAuditWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.9;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeManualRightOfUseAuditLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a manual right of use audit score falls in. */
    public static String classifyManualRightOfUseAudit(double score) {
        if (score < 28.2) {
            return "watch";
        }
        if (score < 44.9) {
            return "medium";
        }
        if (score < 81.1) {
            return "elevated";
        }
        return "critical";
    }
}
