package com.acme.finance.revrec.schedule.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduleMilestoneViews {
    private ScheduleMilestoneViews() {}

    public static ScheduleMilestoneView toScheduleMilestoneView(ScheduleMilestone item) {
        return new ScheduleMilestoneView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getReviewer(),
                Text.truncate(item.getContactEmail(), 120),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getLimit()),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduleMilestoneView> toScheduleMilestoneViews(List<ScheduleMilestone> items) {
        List<ScheduleMilestoneView> views = new ArrayList<>();
        for (ScheduleMilestone item : items) {
            views.add(toScheduleMilestoneView(item));
        }
        return views;
    }

    public static double sumScheduleMilestoneView(ScheduleMilestoneView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedLimit = Integer.parseInt(view.limit());
        return parsedWeight + parsedMaximum + (double) parsedLimit;
    }
}
