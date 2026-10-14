package com.acme.finance.regreport.submission.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SubmissionCycleViews {
    private SubmissionCycleViews() {}

    public static SubmissionCycleView toSubmissionCycleView(SubmissionCycle item) {
        return new SubmissionCycleView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getRetries()),
                item.getGlAccount(),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SubmissionCycleView> toSubmissionCycleViews(List<SubmissionCycle> items) {
        List<SubmissionCycleView> views = new ArrayList<>();
        for (SubmissionCycle item : items) {
            views.add(toSubmissionCycleView(item));
        }
        return views;
    }

    public static double sumSubmissionCycleView(SubmissionCycleView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        double parsedScore = Double.parseDouble(view.score());
        int parsedRetries = Integer.parseInt(view.retriesText());
        return parsedRatio + parsedScore + (double) parsedRetries;
    }
}
