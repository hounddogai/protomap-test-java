package com.acme.finance.regreport.submission.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SubmissionRecordViews {
    private SubmissionRecordViews() {}

    public static SubmissionRecordView toSubmissionRecordView(SubmissionRecord item) {
        return new SubmissionRecordView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isActive()),
                Integer.toString(item.getDurationMinutes()),
                Text.truncate(item.getNotes(), 64),
                Text.truncate(item.getTimezone(), 40),
                item.getName(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SubmissionRecordView> toSubmissionRecordViews(List<SubmissionRecord> items) {
        List<SubmissionRecordView> views = new ArrayList<>();
        for (SubmissionRecord item : items) {
            views.add(toSubmissionRecordView(item));
        }
        return views;
    }

    public static double sumSubmissionRecordView(SubmissionRecordView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedDurationMinutes;
    }
}
