package com.acme.finance.revrec.schedule.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduleMetricViews {
    private ScheduleMetricViews() {}

    public static ScheduleMetricView toScheduleMetricView(ScheduleMetric item) {
        return new ScheduleMetricView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getLimit()),
                item.getSummary(),
                Integer.toString(item.getEndsAt()),
                item.getCategory(),
                item.getPhone(),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduleMetricView> toScheduleMetricViews(List<ScheduleMetric> items) {
        List<ScheduleMetricView> views = new ArrayList<>();
        for (ScheduleMetric item : items) {
            views.add(toScheduleMetricView(item));
        }
        return views;
    }

    public static double sumScheduleMetricView(ScheduleMetricView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        return (double) parsedRevision + (double) parsedLimit + (double) parsedEndsAt;
    }
}
