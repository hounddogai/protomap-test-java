package com.acme.finance.revrec.standaloneprice.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalStandalonePriceVarianceViews {
    private GlobalStandalonePriceVarianceViews() {}

    public static GlobalStandalonePriceVarianceView toGlobalStandalonePriceVarianceView(GlobalStandalonePriceVariance item) {
        return new GlobalStandalonePriceVarianceView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getRetries()),
                item.getSegment(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalStandalonePriceVarianceView> toGlobalStandalonePriceVarianceViews(List<GlobalStandalonePriceVariance> items) {
        List<GlobalStandalonePriceVarianceView> views = new ArrayList<>();
        for (GlobalStandalonePriceVariance item : items) {
            views.add(toGlobalStandalonePriceVarianceView(item));
        }
        return views;
    }

    public static double sumGlobalStandalonePriceVarianceView(GlobalStandalonePriceVarianceView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedRetries + parsedThreshold + parsedCeiling;
    }
}
