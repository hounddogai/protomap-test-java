package com.acme.finance.fpna.headcountplan.claim;

import java.util.List;

public final class RollingHeadcountPlanTemplatePolicies {
    private RollingHeadcountPlanTemplatePolicies() {}

    public static int rollingHeadcountPlanTemplateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 99721.0, in order. */
    public static int rollingHeadcountPlanTemplateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 99721.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
