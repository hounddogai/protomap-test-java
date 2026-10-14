package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.List;

public final class HeadcountPlanReservationPolicies {
    private HeadcountPlanReservationPolicies() {}

    /** Counts how many amounts fit in a budget of 27038.0, in order. */
    public static int headcountPlanReservationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 27038.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a headcount plan reservation score falls in. */
    public static String classifyHeadcountPlanReservation(double score) {
        if (score < 64.3) {
            return "medium";
        }
        if (score < 82.2) {
            return "ok";
        }
        return "minimal";
    }

    public static int headcountPlanReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
