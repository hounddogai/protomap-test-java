package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PrimaryAccrualAssignmentPolicies {
    private PrimaryAccrualAssignmentPolicies() {}

    /** Counts how many amounts fit in a budget of 2376.0, in order. */
    public static int primaryAccrualAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 2376.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int primaryAccrualAssignmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    public static String primaryAccrualAssignmentBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
