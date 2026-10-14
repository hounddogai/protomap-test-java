package com.acme.finance.credit.exposure.segment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedExposureBundleViews {
    private BatchedExposureBundleViews() {}

    public static BatchedExposureBundleView toBatchedExposureBundleView(BatchedExposureBundle item) {
        return new BatchedExposureBundleView(
                item.getCode(),
                item.getName(),
                item.getTimezone(),
                String.valueOf(item.isPinned()),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedExposureBundleView> toBatchedExposureBundleViews(List<BatchedExposureBundle> items) {
        List<BatchedExposureBundleView> views = new ArrayList<>();
        for (BatchedExposureBundle item : items) {
            views.add(toBatchedExposureBundleView(item));
        }
        return views;
    }

    public static double sumBatchedExposureBundleView(BatchedExposureBundleView view) {
        double parsedScore = Double.parseDouble(view.score());
        return parsedScore;
    }
}
