package com.acme.finance.investor.nav.review;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavBundleViews {
    private NavBundleViews() {}

    public static NavBundleView toNavBundleView(NavBundle item) {
        return new NavBundleView(
                item.getCode(),
                item.getName(),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavBundleView> toNavBundleViews(List<NavBundle> items) {
        List<NavBundleView> views = new ArrayList<>();
        for (NavBundle item : items) {
            views.add(toNavBundleView(item));
        }
        return views;
    }

    public static double sumNavBundleView(NavBundleView view) {
        double parsedCost = Double.parseDouble(view.costText());
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        return parsedCost + parsedThreshold + parsedFloorValue;
    }
}
