package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseNoticeViews {
    private PeriodCloseNoticeViews() {}

    public static PeriodCloseNoticeView toPeriodCloseNoticeView(PeriodCloseNotice item) {
        return new PeriodCloseNoticeView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getBookingDate()),
                item.getReviewer(),
                Integer.toString(item.getDurationMinutes()),
                item.getLabel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PeriodCloseNoticeView> toPeriodCloseNoticeViews(List<PeriodCloseNotice> items) {
        List<PeriodCloseNoticeView> views = new ArrayList<>();
        for (PeriodCloseNotice item : items) {
            views.add(toPeriodCloseNoticeView(item));
        }
        return views;
    }

    public static double sumPeriodCloseNoticeView(PeriodCloseNoticeView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        return (double) parsedBookingDate + (double) parsedDurationMinutes;
    }
}
