package com.acme.finance.leasing.lease.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalLeaseScheduleViews {
    private GlobalLeaseScheduleViews() {}

    public static GlobalLeaseScheduleView toGlobalLeaseScheduleView(GlobalLeaseSchedule item) {
        return new GlobalLeaseScheduleView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.isApproved()),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalLeaseScheduleView> toGlobalLeaseScheduleViews(List<GlobalLeaseSchedule> items) {
        List<GlobalLeaseScheduleView> views = new ArrayList<>();
        for (GlobalLeaseSchedule item : items) {
            views.add(toGlobalLeaseScheduleView(item));
        }
        return views;
    }

    public static double sumGlobalLeaseScheduleView(GlobalLeaseScheduleView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        double parsedBudget = Double.parseDouble(view.budgetText());
        return parsedAmount + parsedFxRate + parsedBudget;
    }
}
