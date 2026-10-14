package com.acme.finance.spendctl.receipt.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultReceiptCycleViews {
    private DefaultReceiptCycleViews() {}

    public static DefaultReceiptCycleView toDefaultReceiptCycleView(DefaultReceiptCycle item) {
        return new DefaultReceiptCycleView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultReceiptCycleView> toDefaultReceiptCycleViews(List<DefaultReceiptCycle> items) {
        List<DefaultReceiptCycleView> views = new ArrayList<>();
        for (DefaultReceiptCycle item : items) {
            views.add(toDefaultReceiptCycleView(item));
        }
        return views;
    }

    public static double sumDefaultReceiptCycleView(DefaultReceiptCycleView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedCost = Double.parseDouble(view.cost());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedQuantity + parsedCost + parsedFloorValue;
    }
}
