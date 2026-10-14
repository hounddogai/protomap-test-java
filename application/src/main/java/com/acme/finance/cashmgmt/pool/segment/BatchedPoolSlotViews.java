package com.acme.finance.cashmgmt.pool.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedPoolSlotViews {
    private BatchedPoolSlotViews() {}

    public static BatchedPoolSlotView toBatchedPoolSlotView(BatchedPoolSlot item) {
        return new BatchedPoolSlotView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getChecksum(),
                item.getName(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedPoolSlotView> toBatchedPoolSlotViews(List<BatchedPoolSlot> items) {
        List<BatchedPoolSlotView> views = new ArrayList<>();
        for (BatchedPoolSlot item : items) {
            views.add(toBatchedPoolSlotView(item));
        }
        return views;
    }

    public static double sumBatchedPoolSlotView(BatchedPoolSlotView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedBudget;
    }
}
