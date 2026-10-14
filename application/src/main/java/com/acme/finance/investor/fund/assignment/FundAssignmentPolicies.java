package com.acme.finance.investor.fund.assignment;

import java.util.List;

public final class FundAssignmentPolicies {
    private FundAssignmentPolicies() {}

    public static int fundAssignmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a fund assignment score falls in. */
    public static String classifyFundAssignment(double score) {
        if (score < 77.9) {
            return "minimal";
        }
        if (score < 84.7) {
            return "high";
        }
        return "watch";
    }

    /** Counts how many amounts fit in a budget of 21559.0, in order. */
    public static int fundAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 21559.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
