package com.acme.finance.revrec.schedule.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduleNoticeViews {
    private ScheduleNoticeViews() {}

    public static ScheduleNoticeView toScheduleNoticeView(ScheduleNotice item) {
        return new ScheduleNoticeView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getSummary(),
                Integer.toString(item.getValueDate()),
                Text.truncate(item.getChannel(), 80),
                Integer.toString(item.getRevision()),
                item.getSegment(),
                item.getChecksum(),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduleNoticeView> toScheduleNoticeViews(List<ScheduleNotice> items) {
        List<ScheduleNoticeView> views = new ArrayList<>();
        for (ScheduleNotice item : items) {
            views.add(toScheduleNoticeView(item));
        }
        return views;
    }

    public static double sumScheduleNoticeView(ScheduleNoticeView view) {
        double parsedScore = Double.parseDouble(view.score());
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return parsedScore + parsedMargin + (double) parsedValueDate;
    }
}
