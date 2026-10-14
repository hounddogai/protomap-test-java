package com.acme.finance.spendctl.purchasecard.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardRecordViews {
    private PurchaseCardRecordViews() {}

    public static PurchaseCardRecordView toPurchaseCardRecordView(PurchaseCardRecord item) {
        return new PurchaseCardRecordView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PurchaseCardRecordView> toPurchaseCardRecordViews(List<PurchaseCardRecord> items) {
        List<PurchaseCardRecordView> views = new ArrayList<>();
        for (PurchaseCardRecord item : items) {
            views.add(toPurchaseCardRecordView(item));
        }
        return views;
    }

    public static double sumPurchaseCardRecordView(PurchaseCardRecordView view) {
        double parsedMaximum = Double.parseDouble(view.maximumText());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return parsedMaximum + parsedThreshold;
    }
}
