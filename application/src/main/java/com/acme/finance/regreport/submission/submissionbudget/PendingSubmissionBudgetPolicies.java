package com.acme.finance.regreport.submission.submissionbudget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PendingSubmissionBudgetPolicies {
    private PendingSubmissionBudgetPolicies() {}

    public static String pendingSubmissionBudgetBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a pending submission budget score falls in. */
    public static String classifyPendingSubmissionBudget(double score) {
        if (score < 6.5) {
            return "low";
        }
        if (score < 51.9) {
            return "minimal";
        }
        if (score < 77.7) {
            return "critical";
        }
        if (score < 90.6) {
            return "high";
        }
        return "ok";
    }

    public static List<String> mergePendingSubmissionBudgetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
