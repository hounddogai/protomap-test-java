package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SchedulePreferenceViews {
    private SchedulePreferenceViews() {}

    public static SchedulePreferenceView toSchedulePreferenceView(SchedulePreference item) {
        return new SchedulePreferenceView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Text.truncate(item.getContactEmail(), 120),
                Text.truncate(item.getRegion(), 64),
                String.valueOf(item.isActive()),
                item.getLabel(),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SchedulePreferenceView> toSchedulePreferenceViews(List<SchedulePreference> items) {
        List<SchedulePreferenceView> views = new ArrayList<>();
        for (SchedulePreference item : items) {
            views.add(toSchedulePreferenceView(item));
        }
        return views;
    }

    public static double sumSchedulePreferenceView(SchedulePreferenceView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedPriority = Integer.parseInt(view.priorityText());
        return parsedFxRate + (double) parsedPriority;
    }
}
