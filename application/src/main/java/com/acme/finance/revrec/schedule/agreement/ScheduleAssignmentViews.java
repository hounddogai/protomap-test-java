package com.acme.finance.revrec.schedule.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduleAssignmentViews {
    private ScheduleAssignmentViews() {}

    public static ScheduleAssignmentView toScheduleAssignmentView(ScheduleAssignment item) {
        return new ScheduleAssignmentView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.isActive()),
                Text.truncate(item.getLedgerCode(), 120),
                item.getContactEmail(),
                Text.truncate(item.getGlAccount(), 40),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduleAssignmentView> toScheduleAssignmentViews(List<ScheduleAssignment> items) {
        List<ScheduleAssignmentView> views = new ArrayList<>();
        for (ScheduleAssignment item : items) {
            views.add(toScheduleAssignmentView(item));
        }
        return views;
    }

    public static double sumScheduleAssignmentView(ScheduleAssignmentView view) {
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedRevision = Integer.parseInt(view.revisionText());
        return (double) parsedValueDate + (double) parsedExpiresAt + (double) parsedRevision;
    }
}
