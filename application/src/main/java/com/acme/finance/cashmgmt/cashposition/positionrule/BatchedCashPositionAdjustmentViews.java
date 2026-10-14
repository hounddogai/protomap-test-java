package com.acme.finance.cashmgmt.cashposition.positionrule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedCashPositionAdjustmentViews {
    private BatchedCashPositionAdjustmentViews() {}

    public static BatchedCashPositionAdjustmentView toBatchedCashPositionAdjustmentView(BatchedCashPositionAdjustment item) {
        return new BatchedCashPositionAdjustmentView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Text.truncate(item.getSource(), 120),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getPhone(), 64),
                Integer.toString(item.getPriority()),
                item.getChecksum(),
                Integer.toString(item.getCreatedAt()),
                Text.truncate(item.getSegment(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedCashPositionAdjustmentView> toBatchedCashPositionAdjustmentViews(List<BatchedCashPositionAdjustment> items) {
        List<BatchedCashPositionAdjustmentView> views = new ArrayList<>();
        for (BatchedCashPositionAdjustment item : items) {
            views.add(toBatchedCashPositionAdjustmentView(item));
        }
        return views;
    }

    public static double sumBatchedCashPositionAdjustmentView(BatchedCashPositionAdjustmentView view) {
        double parsedMinimum = Double.parseDouble(view.minimumText());
        int parsedPriority = Integer.parseInt(view.priorityText());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return parsedMinimum + (double) parsedPriority + (double) parsedCreatedAt;
    }
}
