package com.acme.finance.regreport.validation.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledValidationPlanViews {
    private ScheduledValidationPlanViews() {}

    public static ScheduledValidationPlanView toScheduledValidationPlanView(ScheduledValidationPlan item) {
        return new ScheduledValidationPlanView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getStartsAt()),
                item.getCategory(),
                Integer.toString(item.getDurationMinutes()),
                item.getUnit(),
                item.getCountry(),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledValidationPlanView> toScheduledValidationPlanViews(List<ScheduledValidationPlan> items) {
        List<ScheduledValidationPlanView> views = new ArrayList<>();
        for (ScheduledValidationPlan item : items) {
            views.add(toScheduledValidationPlanView(item));
        }
        return views;
    }

    public static double sumScheduledValidationPlanView(ScheduledValidationPlanView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return (double) parsedStartsAt + (double) parsedDurationMinutes + (double) parsedQuantity;
    }
}
