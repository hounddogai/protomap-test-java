package com.acme.finance.regreport.submission.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class SubmissionSummaryPolicies {
    private SubmissionSummaryPolicies() {}

    /** Counts how many amounts fit in a budget of 54701.0, in order. */
    public static int submissionSummaryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54701.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeSubmissionSummaryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a submission summary score falls in. */
    public static String classifySubmissionSummary(double score) {
        if (score < 1.9) {
            return "elevated";
        }
        if (score < 10.5) {
            return "low";
        }
        if (score < 87.1) {
            return "minimal";
        }
        return "ok";
    }
}
