package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledRenewalAssignmentViews {
    private ScheduledRenewalAssignmentViews() {}

    public static ScheduledRenewalAssignmentView toScheduledRenewalAssignmentView(ScheduledRenewalAssignment item) {
        return new ScheduledRenewalAssignmentView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                String.valueOf(item.isArchived()),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledRenewalAssignmentView> toScheduledRenewalAssignmentViews(List<ScheduledRenewalAssignment> items) {
        List<ScheduledRenewalAssignmentView> views = new ArrayList<>();
        for (ScheduledRenewalAssignment item : items) {
            views.add(toScheduledRenewalAssignmentView(item));
        }
        return views;
    }

    public static double sumScheduledRenewalAssignmentView(ScheduledRenewalAssignmentView view) {
        double parsedScore = Double.parseDouble(view.score());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return parsedScore + parsedFloorValue + (double) parsedEndsAt;
    }
}
