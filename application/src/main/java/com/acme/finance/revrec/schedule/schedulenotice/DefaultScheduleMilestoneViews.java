package com.acme.finance.revrec.schedule.schedulenotice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultScheduleMilestoneViews {
    private DefaultScheduleMilestoneViews() {}

    public static DefaultScheduleMilestoneView toDefaultScheduleMilestoneView(DefaultScheduleMilestone item) {
        return new DefaultScheduleMilestoneView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Text.truncate(item.getNotes(), 120),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getCategory(),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getStartsAt()),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultScheduleMilestoneView> toDefaultScheduleMilestoneViews(List<DefaultScheduleMilestone> items) {
        List<DefaultScheduleMilestoneView> views = new ArrayList<>();
        for (DefaultScheduleMilestone item : items) {
            views.add(toDefaultScheduleMilestoneView(item));
        }
        return views;
    }

    public static double sumDefaultScheduleMilestoneView(DefaultScheduleMilestoneView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        double parsedCost = Double.parseDouble(view.cost());
        return parsedScore + (double) parsedDurationMinutes + parsedCost;
    }
}
