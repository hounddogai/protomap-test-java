package com.acme.finance.investor.commitment.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryCommitmentAssignmentPolicies {
    private PrimaryCommitmentAssignmentPolicies() {}

    /** Counts how many amounts fit in a budget of 96486.0, in order. */
    public static int primaryCommitmentAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 96486.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergePrimaryCommitmentAssignmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
