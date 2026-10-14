package com.acme.finance.revrec.schedule.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SchedulePlanViews {
    private SchedulePlanViews() {}

    public static SchedulePlanView toSchedulePlanView(SchedulePlan item) {
        return new SchedulePlanView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getGraceDays()),
                item.getNotes(),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SchedulePlanView> toSchedulePlanViews(List<SchedulePlan> items) {
        List<SchedulePlanView> views = new ArrayList<>();
        for (SchedulePlan item : items) {
            views.add(toSchedulePlanView(item));
        }
        return views;
    }

    public static double sumSchedulePlanView(SchedulePlanView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        return (double) parsedGraceDays + (double) parsedExpiresAt;
    }
}
