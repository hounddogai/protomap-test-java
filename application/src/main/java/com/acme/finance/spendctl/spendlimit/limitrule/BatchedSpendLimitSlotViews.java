package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedSpendLimitSlotViews {
    private BatchedSpendLimitSlotViews() {}

    public static BatchedSpendLimitSlotView toBatchedSpendLimitSlotView(BatchedSpendLimitSlot item) {
        return new BatchedSpendLimitSlotView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getCapacity()),
                item.getDescription(),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getOwnerId(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedSpendLimitSlotView> toBatchedSpendLimitSlotViews(List<BatchedSpendLimitSlot> items) {
        List<BatchedSpendLimitSlotView> views = new ArrayList<>();
        for (BatchedSpendLimitSlot item : items) {
            views.add(toBatchedSpendLimitSlotView(item));
        }
        return views;
    }

    public static double sumBatchedSpendLimitSlotView(BatchedSpendLimitSlotView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedFxRate + (double) parsedCapacity;
    }
}
