package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduleScoreViews {
    private ScheduleScoreViews() {}

    public static ScheduleScoreView toScheduleScoreView(ScheduleScore item) {
        return new ScheduleScoreView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduleScoreView> toScheduleScoreViews(List<ScheduleScore> items) {
        List<ScheduleScoreView> views = new ArrayList<>();
        for (ScheduleScore item : items) {
            views.add(toScheduleScoreView(item));
        }
        return views;
    }

    public static double sumScheduleScoreView(ScheduleScoreView view) {
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        return parsedThreshold + (double) parsedCapacity + parsedInterestRate;
    }
}
