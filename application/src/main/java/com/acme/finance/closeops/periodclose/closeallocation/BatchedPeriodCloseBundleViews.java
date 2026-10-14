package com.acme.finance.closeops.periodclose.closeallocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedPeriodCloseBundleViews {
    private BatchedPeriodCloseBundleViews() {}

    public static BatchedPeriodCloseBundleView toBatchedPeriodCloseBundleView(BatchedPeriodCloseBundle item) {
        return new BatchedPeriodCloseBundleView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Text.truncate(item.getCostCenter(), 80),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedPeriodCloseBundleView> toBatchedPeriodCloseBundleViews(List<BatchedPeriodCloseBundle> items) {
        List<BatchedPeriodCloseBundleView> views = new ArrayList<>();
        for (BatchedPeriodCloseBundle item : items) {
            views.add(toBatchedPeriodCloseBundleView(item));
        }
        return views;
    }

    public static double sumBatchedPeriodCloseBundleView(BatchedPeriodCloseBundleView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedMaximum + parsedFloorValue + (double) parsedCapacity;
    }
}
