package com.acme.finance.investor.capitalcall.callcycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientCapitalCallThresholdViews {
    private LenientCapitalCallThresholdViews() {}

    public static LenientCapitalCallThresholdView toLenientCapitalCallThresholdView(LenientCapitalCallThreshold item) {
        return new LenientCapitalCallThresholdView(
                item.getCode(),
                item.getTitle(),
                item.getUnit(),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientCapitalCallThresholdView> toLenientCapitalCallThresholdViews(List<LenientCapitalCallThreshold> items) {
        List<LenientCapitalCallThresholdView> views = new ArrayList<>();
        for (LenientCapitalCallThreshold item : items) {
            views.add(toLenientCapitalCallThresholdView(item));
        }
        return views;
    }

    public static double sumLenientCapitalCallThresholdView(LenientCapitalCallThresholdView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedQuantity + parsedFloorValue;
    }
}
