package com.acme.finance.revrec.schedule.schedulenotice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictScheduleNoticeViews {
    private StrictScheduleNoticeViews() {}

    public static StrictScheduleNoticeView toStrictScheduleNoticeView(StrictScheduleNotice item) {
        return new StrictScheduleNoticeView(
                item.getCode(),
                item.getTitle(),
                item.getSource(),
                item.getUnit(),
                item.getReviewer(),
                String.valueOf(item.isApproved()),
                String.valueOf(item.isArchived()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictScheduleNoticeView> toStrictScheduleNoticeViews(List<StrictScheduleNotice> items) {
        List<StrictScheduleNoticeView> views = new ArrayList<>();
        for (StrictScheduleNotice item : items) {
            views.add(toStrictScheduleNoticeView(item));
        }
        return views;
    }

    public static double sumStrictScheduleNoticeView(StrictScheduleNoticeView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedQuantity;
    }
}
