package com.acme.finance.revrec.schedule.globalschedulebatch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalScheduleMetricViews {
    private SeasonalScheduleMetricViews() {}

    public static SeasonalScheduleMetricView toSeasonalScheduleMetricView(SeasonalScheduleMetric item) {
        return new SeasonalScheduleMetricView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getBatchSize()),
                Text.truncate(item.getSource(), 64),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalScheduleMetricView> toSeasonalScheduleMetricViews(List<SeasonalScheduleMetric> items) {
        List<SeasonalScheduleMetricView> views = new ArrayList<>();
        for (SeasonalScheduleMetric item : items) {
            views.add(toSeasonalScheduleMetricView(item));
        }
        return views;
    }

    public static double sumSeasonalScheduleMetricView(SeasonalScheduleMetricView view) {
        int parsedLimit = Integer.parseInt(view.limitText());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedRetries = Integer.parseInt(view.retries());
        return (double) parsedLimit + (double) parsedBatchSize + (double) parsedRetries;
    }
}
