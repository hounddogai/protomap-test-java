package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardAdjustmentViews {
    private PurchaseCardAdjustmentViews() {}

    public static PurchaseCardAdjustmentView toPurchaseCardAdjustmentView(PurchaseCardAdjustment item) {
        return new PurchaseCardAdjustmentView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getBatchSize()),
                Text.truncate(item.getInvoiceRef(), 40),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PurchaseCardAdjustmentView> toPurchaseCardAdjustmentViews(List<PurchaseCardAdjustment> items) {
        List<PurchaseCardAdjustmentView> views = new ArrayList<>();
        for (PurchaseCardAdjustment item : items) {
            views.add(toPurchaseCardAdjustmentView(item));
        }
        return views;
    }

    public static double sumPurchaseCardAdjustmentView(PurchaseCardAdjustmentView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return (double) parsedDurationMinutes + (double) parsedBatchSize + (double) parsedGraceDays;
    }
}
