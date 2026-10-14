package com.acme.finance.revrec.schedule.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledScheduleAssignmentViews {
    private ScheduledScheduleAssignmentViews() {}

    public static ScheduledScheduleAssignmentView toScheduledScheduleAssignmentView(ScheduledScheduleAssignment item) {
        return new ScheduledScheduleAssignmentView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 64),
                item.getGlAccount(),
                Integer.toString(item.getCapacity()),
                Text.truncate(item.getSource(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledScheduleAssignmentView> toScheduledScheduleAssignmentViews(List<ScheduledScheduleAssignment> items) {
        List<ScheduledScheduleAssignmentView> views = new ArrayList<>();
        for (ScheduledScheduleAssignment item : items) {
            views.add(toScheduledScheduleAssignmentView(item));
        }
        return views;
    }

    public static double sumScheduledScheduleAssignmentView(ScheduledScheduleAssignmentView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedCapacity;
    }
}
