package com.acme.finance.taxops.filing.filingmanifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingAssignmentViews {
    private FilingAssignmentViews() {}

    public static FilingAssignmentView toFilingAssignmentView(FilingAssignment item) {
        return new FilingAssignmentView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                item.getInvoiceRef(),
                Integer.toString(item.getAttempts()),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getDurationMinutes()),
                Text.truncate(item.getSummary(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingAssignmentView> toFilingAssignmentViews(List<FilingAssignment> items) {
        List<FilingAssignmentView> views = new ArrayList<>();
        for (FilingAssignment item : items) {
            views.add(toFilingAssignmentView(item));
        }
        return views;
    }

    public static double sumFilingAssignmentView(FilingAssignmentView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedAttempts + (double) parsedDurationMinutes;
    }
}
