package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceBundleViews {
    private StandalonePriceBundleViews() {}

    public static StandalonePriceBundleView toStandalonePriceBundleView(StandalonePriceBundle item) {
        return new StandalonePriceBundleView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.isArchived()),
                item.getChecksum(),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StandalonePriceBundleView> toStandalonePriceBundleViews(List<StandalonePriceBundle> items) {
        List<StandalonePriceBundleView> views = new ArrayList<>();
        for (StandalonePriceBundle item : items) {
            views.add(toStandalonePriceBundleView(item));
        }
        return views;
    }

    public static double sumStandalonePriceBundleView(StandalonePriceBundleView view) {
        int parsedCapacity = Integer.parseInt(view.capacityText());
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return (double) parsedCapacity + parsedMargin + parsedApprovalLimit;
    }
}
