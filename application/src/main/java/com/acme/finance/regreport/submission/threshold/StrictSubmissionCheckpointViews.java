package com.acme.finance.regreport.submission.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictSubmissionCheckpointViews {
    private StrictSubmissionCheckpointViews() {}

    public static StrictSubmissionCheckpointView toStrictSubmissionCheckpointView(StrictSubmissionCheckpoint item) {
        return new StrictSubmissionCheckpointView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictSubmissionCheckpointView> toStrictSubmissionCheckpointViews(List<StrictSubmissionCheckpoint> items) {
        List<StrictSubmissionCheckpointView> views = new ArrayList<>();
        for (StrictSubmissionCheckpoint item : items) {
            views.add(toStrictSubmissionCheckpointView(item));
        }
        return views;
    }

    public static double sumStrictSubmissionCheckpointView(StrictSubmissionCheckpointView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedPrincipal + parsedMargin + (double) parsedTenorDays;
    }
}
