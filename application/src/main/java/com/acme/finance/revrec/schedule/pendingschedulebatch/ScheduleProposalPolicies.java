package com.acme.finance.revrec.schedule.pendingschedulebatch;

import java.util.List;
import java.util.Locale;

public final class ScheduleProposalPolicies {
    private ScheduleProposalPolicies() {}

    /** Counts how many amounts fit in a budget of 87278.0, in order. */
    public static int scheduleProposalBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 87278.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a schedule proposal code in its canonical SP- form. */
    public static String normalizeScheduleProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SP-")) {
            return clean;
        }
        return String.format("SP-%s", clean.replace(" ", "-"));
    }
}
