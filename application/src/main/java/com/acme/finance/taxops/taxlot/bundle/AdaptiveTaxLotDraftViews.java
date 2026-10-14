package com.acme.finance.taxops.taxlot.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveTaxLotDraftViews {
    private AdaptiveTaxLotDraftViews() {}

    public static AdaptiveTaxLotDraftView toAdaptiveTaxLotDraftView(AdaptiveTaxLotDraft item) {
        return new AdaptiveTaxLotDraftView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getWindowDays()),
                item.getTimezone(),
                item.getRegion(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveTaxLotDraftView> toAdaptiveTaxLotDraftViews(List<AdaptiveTaxLotDraft> items) {
        List<AdaptiveTaxLotDraftView> views = new ArrayList<>();
        for (AdaptiveTaxLotDraft item : items) {
            views.add(toAdaptiveTaxLotDraftView(item));
        }
        return views;
    }

    public static double sumAdaptiveTaxLotDraftView(AdaptiveTaxLotDraftView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return parsedThreshold + parsedMargin + (double) parsedWindowDays;
    }
}
