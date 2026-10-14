package com.acme.finance.investor.nav.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledNavAdjustmentViews {
    private ScheduledNavAdjustmentViews() {}

    public static ScheduledNavAdjustmentView toScheduledNavAdjustmentView(ScheduledNavAdjustment item) {
        return new ScheduledNavAdjustmentView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getEntityCode(), 40),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledNavAdjustmentView> toScheduledNavAdjustmentViews(List<ScheduledNavAdjustment> items) {
        List<ScheduledNavAdjustmentView> views = new ArrayList<>();
        for (ScheduledNavAdjustment item : items) {
            views.add(toScheduledNavAdjustmentView(item));
        }
        return views;
    }

    public static double sumScheduledNavAdjustmentView(ScheduledNavAdjustmentView view) {
        double parsedBudget = Double.parseDouble(view.budgetText());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedBudget + (double) parsedTenorDays + (double) parsedBookingDate;
    }
}
