package com.acme.finance.regreport.submission.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredSubmissionThresholdViews {
    private TieredSubmissionThresholdViews() {}

    public static TieredSubmissionThresholdView toTieredSubmissionThresholdView(TieredSubmissionThreshold item) {
        return new TieredSubmissionThresholdView(
                item.getCode(),
                item.getName(),
                item.getUnit(),
                item.getRegion(),
                item.getTitle(),
                String.valueOf(item.isActive()),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredSubmissionThresholdView> toTieredSubmissionThresholdViews(List<TieredSubmissionThreshold> items) {
        List<TieredSubmissionThresholdView> views = new ArrayList<>();
        for (TieredSubmissionThreshold item : items) {
            views.add(toTieredSubmissionThresholdView(item));
        }
        return views;
    }

    public static double sumTieredSubmissionThresholdView(TieredSubmissionThresholdView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedLimit = Integer.parseInt(view.limit());
        return parsedMaximum + (double) parsedLimit;
    }
}
