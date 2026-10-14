package com.acme.finance.closeops.reconciliation.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationRequestViews {
    private ReconciliationRequestViews() {}

    public static ReconciliationRequestView toReconciliationRequestView(ReconciliationRequest item) {
        return new ReconciliationRequestView(
                item.getCode(),
                item.getName(),
                item.getSource(),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.isVisible()),
                item.getContactEmail(),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationRequestView> toReconciliationRequestViews(List<ReconciliationRequest> items) {
        List<ReconciliationRequestView> views = new ArrayList<>();
        for (ReconciliationRequest item : items) {
            views.add(toReconciliationRequestView(item));
        }
        return views;
    }

    public static double sumReconciliationRequestView(ReconciliationRequestView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedQuantity;
    }
}
