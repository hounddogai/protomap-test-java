package com.acme.finance.closeops.reconciliation.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationSlotViews {
    private ReconciliationSlotViews() {}

    public static ReconciliationSlotView toReconciliationSlotView(ReconciliationSlot item) {
        return new ReconciliationSlotView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getQuantity()),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationSlotView> toReconciliationSlotViews(List<ReconciliationSlot> items) {
        List<ReconciliationSlotView> views = new ArrayList<>();
        for (ReconciliationSlot item : items) {
            views.add(toReconciliationSlotView(item));
        }
        return views;
    }

    public static double sumReconciliationSlotView(ReconciliationSlotView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedGraceDays + (double) parsedQuantity + parsedThreshold;
    }
}
