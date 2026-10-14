package com.acme.finance.regreport.submission.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualSubmissionRecordViews {
    private ManualSubmissionRecordViews() {}

    public static ManualSubmissionRecordView toManualSubmissionRecordView(ManualSubmissionRecord item) {
        return new ManualSubmissionRecordView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.isArchived()),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualSubmissionRecordView> toManualSubmissionRecordViews(List<ManualSubmissionRecord> items) {
        List<ManualSubmissionRecordView> views = new ArrayList<>();
        for (ManualSubmissionRecord item : items) {
            views.add(toManualSubmissionRecordView(item));
        }
        return views;
    }

    public static double sumManualSubmissionRecordView(ManualSubmissionRecordView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedRate = Double.parseDouble(view.rate());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return (double) parsedWindowDays + parsedRate + (double) parsedBatchSize;
    }
}
