package com.acme.finance.spendctl.receipt.receiptscore;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReceiptAssignmentViews {
    private ReceiptAssignmentViews() {}

    public static ReceiptAssignmentView toReceiptAssignmentView(ReceiptAssignment item) {
        return new ReceiptAssignmentView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getUpdatedAt()),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReceiptAssignmentView> toReceiptAssignmentViews(List<ReceiptAssignment> items) {
        List<ReceiptAssignmentView> views = new ArrayList<>();
        for (ReceiptAssignment item : items) {
            views.add(toReceiptAssignmentView(item));
        }
        return views;
    }

    public static double sumReceiptAssignmentView(ReceiptAssignmentView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return parsedMaximum + parsedWeight + (double) parsedUpdatedAt;
    }
}
