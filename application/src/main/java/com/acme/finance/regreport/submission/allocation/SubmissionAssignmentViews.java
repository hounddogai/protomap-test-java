package com.acme.finance.regreport.submission.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SubmissionAssignmentViews {
    private SubmissionAssignmentViews() {}

    public static SubmissionAssignmentView toSubmissionAssignmentView(SubmissionAssignment item) {
        return new SubmissionAssignmentView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SubmissionAssignmentView> toSubmissionAssignmentViews(List<SubmissionAssignment> items) {
        List<SubmissionAssignmentView> views = new ArrayList<>();
        for (SubmissionAssignment item : items) {
            views.add(toSubmissionAssignmentView(item));
        }
        return views;
    }

    public static double sumSubmissionAssignmentView(SubmissionAssignmentView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return (double) parsedDurationMinutes + parsedMaximum;
    }
}
