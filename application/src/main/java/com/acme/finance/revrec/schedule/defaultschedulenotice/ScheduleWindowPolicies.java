package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.List;
import java.util.Locale;

public final class ScheduleWindowPolicies {
    private ScheduleWindowPolicies() {}

    /** Counts how many amounts fit in a budget of 66791.0, in order. */
    public static int scheduleWindowBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 66791.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a schedule window code in its canonical SW- form. */
    public static String normalizeScheduleWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SW-")) {
            return clean;
        }
        return String.format("SW-%s", clean.replace(" ", "-"));
    }
}
