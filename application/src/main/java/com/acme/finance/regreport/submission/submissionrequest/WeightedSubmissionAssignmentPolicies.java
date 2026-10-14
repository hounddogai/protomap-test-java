package com.acme.finance.regreport.submission.submissionrequest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class WeightedSubmissionAssignmentPolicies {
    private WeightedSubmissionAssignmentPolicies() {}

    /** Counts how many amounts fit in a budget of 62205.0, in order. */
    public static int weightedSubmissionAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 62205.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a weighted submission assignment code in its canonical WSA- form. */
    public static String normalizeWeightedSubmissionAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WSA-")) {
            return clean;
        }
        return String.format("WSA-%s", clean.replace(" ", "-"));
    }

    public static double weightedSubmissionAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.34;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
