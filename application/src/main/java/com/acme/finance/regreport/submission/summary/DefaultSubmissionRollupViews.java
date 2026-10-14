package com.acme.finance.regreport.submission.summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultSubmissionRollupViews {
    private DefaultSubmissionRollupViews() {}

    public static DefaultSubmissionRollupView toDefaultSubmissionRollupView(DefaultSubmissionRollup item) {
        return new DefaultSubmissionRollupView(
                item.getCode(),
                item.getLabel(),
                item.getCounterparty(),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultSubmissionRollupView> toDefaultSubmissionRollupViews(List<DefaultSubmissionRollup> items) {
        List<DefaultSubmissionRollupView> views = new ArrayList<>();
        for (DefaultSubmissionRollup item : items) {
            views.add(toDefaultSubmissionRollupView(item));
        }
        return views;
    }

    public static double sumDefaultSubmissionRollupView(DefaultSubmissionRollupView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedDurationMinutes + parsedMargin + parsedInterestRate;
    }
}
