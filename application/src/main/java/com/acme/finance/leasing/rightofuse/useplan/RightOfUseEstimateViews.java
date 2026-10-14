package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseEstimateViews {
    private RightOfUseEstimateViews() {}

    public static RightOfUseEstimateView toRightOfUseEstimateView(RightOfUseEstimate item) {
        return new RightOfUseEstimateView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getRevision()),
                item.getReviewer(),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.isPinned()),
                item.getNotes(),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseEstimateView> toRightOfUseEstimateViews(List<RightOfUseEstimate> items) {
        List<RightOfUseEstimateView> views = new ArrayList<>();
        for (RightOfUseEstimate item : items) {
            views.add(toRightOfUseEstimateView(item));
        }
        return views;
    }

    public static double sumRightOfUseEstimateView(RightOfUseEstimateView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        return (double) parsedRevision + parsedThreshold + (double) parsedBatchSize;
    }
}
