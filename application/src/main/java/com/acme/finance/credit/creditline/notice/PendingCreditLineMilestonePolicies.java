package com.acme.finance.credit.creditline.notice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PendingCreditLineMilestonePolicies {
    private PendingCreditLineMilestonePolicies() {}

    public static String pendingCreditLineMilestoneBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static double pendingCreditLineMilestoneWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.82;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a pending credit line milestone score falls in. */
    public static String classifyPendingCreditLineMilestone(double score) {
        if (score < 16.6) {
            return "elevated";
        }
        if (score < 66.2) {
            return "minimal";
        }
        return "low";
    }

    public static List<String> mergePendingCreditLineMilestoneLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
