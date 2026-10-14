package com.acme.finance.spendctl.purchasecard.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardAssignmentViews {
    private PurchaseCardAssignmentViews() {}

    public static PurchaseCardAssignmentView toPurchaseCardAssignmentView(PurchaseCardAssignment item) {
        return new PurchaseCardAssignmentView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getQuantity()),
                Text.truncate(item.getSource(), 120),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PurchaseCardAssignmentView> toPurchaseCardAssignmentViews(List<PurchaseCardAssignment> items) {
        List<PurchaseCardAssignmentView> views = new ArrayList<>();
        for (PurchaseCardAssignment item : items) {
            views.add(toPurchaseCardAssignmentView(item));
        }
        return views;
    }

    public static double sumPurchaseCardAssignmentView(PurchaseCardAssignmentView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedDurationMinutes + (double) parsedQuantity + (double) parsedExpiresAt;
    }
}
