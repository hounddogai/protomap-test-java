package com.acme.finance.revrec.schedule.defaultschedulenotice;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class SeasonalScheduleNoticePolicies {
    private SeasonalScheduleNoticePolicies() {}

    /** Counts how many amounts fit in a budget of 37776.0, in order. */
    public static int seasonalScheduleNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 37776.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double seasonalScheduleNoticeWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.99;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
