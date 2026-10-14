package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveScheduleAssignmentViews {
    private AdaptiveScheduleAssignmentViews() {}

    public static AdaptiveScheduleAssignmentView toAdaptiveScheduleAssignmentView(AdaptiveScheduleAssignment item) {
        return new AdaptiveScheduleAssignmentView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveScheduleAssignmentView> toAdaptiveScheduleAssignmentViews(List<AdaptiveScheduleAssignment> items) {
        List<AdaptiveScheduleAssignmentView> views = new ArrayList<>();
        for (AdaptiveScheduleAssignment item : items) {
            views.add(toAdaptiveScheduleAssignmentView(item));
        }
        return views;
    }

    public static double sumAdaptiveScheduleAssignmentView(AdaptiveScheduleAssignmentView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        double parsedScore = Double.parseDouble(view.score());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return (double) parsedExpiresAt + parsedScore + (double) parsedGraceDays;
    }
}
