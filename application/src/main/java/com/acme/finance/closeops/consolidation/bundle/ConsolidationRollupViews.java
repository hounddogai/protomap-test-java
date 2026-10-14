package com.acme.finance.closeops.consolidation.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationRollupViews {
    private ConsolidationRollupViews() {}

    public static ConsolidationRollupView toConsolidationRollupView(ConsolidationRollup item) {
        return new ConsolidationRollupView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                item.getLocale(),
                item.getTitle(),
                Text.truncate(item.getSummary(), 40),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ConsolidationRollupView> toConsolidationRollupViews(List<ConsolidationRollup> items) {
        List<ConsolidationRollupView> views = new ArrayList<>();
        for (ConsolidationRollup item : items) {
            views.add(toConsolidationRollupView(item));
        }
        return views;
    }

    public static double sumConsolidationRollupView(ConsolidationRollupView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedBookingDate + parsedThreshold + parsedCeiling;
    }
}
