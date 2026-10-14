package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveContractSegmentViews {
    private AdaptiveContractSegmentViews() {}

    public static AdaptiveContractSegmentView toAdaptiveContractSegmentView(AdaptiveContractSegment item) {
        return new AdaptiveContractSegmentView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getDurationMinutes()),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getWindowDays()),
                item.getSegment(),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveContractSegmentView> toAdaptiveContractSegmentViews(List<AdaptiveContractSegment> items) {
        List<AdaptiveContractSegmentView> views = new ArrayList<>();
        for (AdaptiveContractSegment item : items) {
            views.add(toAdaptiveContractSegmentView(item));
        }
        return views;
    }

    public static double sumAdaptiveContractSegmentView(AdaptiveContractSegmentView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedMargin = Double.parseDouble(view.marginText());
        return (double) parsedDurationMinutes + parsedThreshold + parsedMargin;
    }
}
