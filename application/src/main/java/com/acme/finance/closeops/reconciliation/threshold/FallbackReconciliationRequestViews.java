package com.acme.finance.closeops.reconciliation.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackReconciliationRequestViews {
    private FallbackReconciliationRequestViews() {}

    public static FallbackReconciliationRequestView toFallbackReconciliationRequestView(FallbackReconciliationRequest item) {
        return new FallbackReconciliationRequestView(
                item.getCode(),
                item.getTitle(),
                item.getSource(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackReconciliationRequestView> toFallbackReconciliationRequestViews(List<FallbackReconciliationRequest> items) {
        List<FallbackReconciliationRequestView> views = new ArrayList<>();
        for (FallbackReconciliationRequest item : items) {
            views.add(toFallbackReconciliationRequestView(item));
        }
        return views;
    }

    public static double sumFallbackReconciliationRequestView(FallbackReconciliationRequestView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        return parsedBudget + (double) parsedBatchSize + parsedMinimum;
    }
}
