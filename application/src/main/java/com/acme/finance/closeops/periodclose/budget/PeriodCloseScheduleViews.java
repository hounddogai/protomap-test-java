package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseScheduleViews {
    private PeriodCloseScheduleViews() {}

    public static PeriodCloseScheduleView toPeriodCloseScheduleView(PeriodCloseSchedule item) {
        return new PeriodCloseScheduleView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.isApproved()),
                Text.truncate(item.getDescription(), 80),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PeriodCloseScheduleView> toPeriodCloseScheduleViews(List<PeriodCloseSchedule> items) {
        List<PeriodCloseScheduleView> views = new ArrayList<>();
        for (PeriodCloseSchedule item : items) {
            views.add(toPeriodCloseScheduleView(item));
        }
        return views;
    }

    public static double sumPeriodCloseScheduleView(PeriodCloseScheduleView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedAmount + (double) parsedCreatedAt + (double) parsedBookingDate;
    }
}
