package com.acme.finance.revrec.schedule.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalScheduleNoticeViews {
    private GlobalScheduleNoticeViews() {}

    public static GlobalScheduleNoticeView toGlobalScheduleNoticeView(GlobalScheduleNotice item) {
        return new GlobalScheduleNoticeView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getLabel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalScheduleNoticeView> toGlobalScheduleNoticeViews(List<GlobalScheduleNotice> items) {
        List<GlobalScheduleNoticeView> views = new ArrayList<>();
        for (GlobalScheduleNotice item : items) {
            views.add(toGlobalScheduleNoticeView(item));
        }
        return views;
    }

    public static double sumGlobalScheduleNoticeView(GlobalScheduleNoticeView view) {
        double parsedMinimum = Double.parseDouble(view.minimumText());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        double parsedExposure = Double.parseDouble(view.exposure());
        return parsedMinimum + (double) parsedStartsAt + parsedExposure;
    }
}
