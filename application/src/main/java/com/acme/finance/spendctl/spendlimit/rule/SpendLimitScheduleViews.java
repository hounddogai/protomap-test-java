package com.acme.finance.spendctl.spendlimit.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitScheduleViews {
    private SpendLimitScheduleViews() {}

    public static SpendLimitScheduleView toSpendLimitScheduleView(SpendLimitSchedule item) {
        return new SpendLimitScheduleView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitScheduleView> toSpendLimitScheduleViews(List<SpendLimitSchedule> items) {
        List<SpendLimitScheduleView> views = new ArrayList<>();
        for (SpendLimitSchedule item : items) {
            views.add(toSpendLimitScheduleView(item));
        }
        return views;
    }

    public static double sumSpendLimitScheduleView(SpendLimitScheduleView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedPrincipal + parsedBudget + parsedInterestRate;
    }
}
