package com.acme.finance.leasing.rightofuse.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyRightOfUseDraftViews {
    private LegacyRightOfUseDraftViews() {}

    public static LegacyRightOfUseDraftView toLegacyRightOfUseDraftView(LegacyRightOfUseDraft item) {
        return new LegacyRightOfUseDraftView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getWindowDays()),
                item.getLabel(),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Text.truncate(item.getNotes(), 80),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyRightOfUseDraftView> toLegacyRightOfUseDraftViews(List<LegacyRightOfUseDraft> items) {
        List<LegacyRightOfUseDraftView> views = new ArrayList<>();
        for (LegacyRightOfUseDraft item : items) {
            views.add(toLegacyRightOfUseDraftView(item));
        }
        return views;
    }

    public static double sumLegacyRightOfUseDraftView(LegacyRightOfUseDraftView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return (double) parsedWindowDays + (double) parsedBatchSize + parsedFxRate;
    }
}
