package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledReconciliationGroupViews {
    private ScheduledReconciliationGroupViews() {}

    public static ScheduledReconciliationGroupView toScheduledReconciliationGroupView(ScheduledReconciliationGroup item) {
        return new ScheduledReconciliationGroupView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getWindowDays()),
                Text.truncate(item.getLocale(), 64),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getGraceDays()),
                Text.truncate(item.getCurrency(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledReconciliationGroupView> toScheduledReconciliationGroupViews(List<ScheduledReconciliationGroup> items) {
        List<ScheduledReconciliationGroupView> views = new ArrayList<>();
        for (ScheduledReconciliationGroup item : items) {
            views.add(toScheduledReconciliationGroupView(item));
        }
        return views;
    }

    public static double sumScheduledReconciliationGroupView(ScheduledReconciliationGroupView view) {
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedAttempts + parsedRatio + (double) parsedWindowDays;
    }
}
