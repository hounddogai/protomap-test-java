package com.acme.finance.revrec.schedule.schedulebatch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduleTemplateViews {
    private ScheduleTemplateViews() {}

    public static ScheduleTemplateView toScheduleTemplateView(ScheduleTemplate item) {
        return new ScheduleTemplateView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                Integer.toString(item.getAttempts()),
                Text.truncate(item.getGlAccount(), 120),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduleTemplateView> toScheduleTemplateViews(List<ScheduleTemplate> items) {
        List<ScheduleTemplateView> views = new ArrayList<>();
        for (ScheduleTemplate item : items) {
            views.add(toScheduleTemplateView(item));
        }
        return views;
    }

    public static double sumScheduleTemplateView(ScheduleTemplateView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        return (double) parsedAttempts + parsedMinimum + (double) parsedExpiresAt;
    }
}
