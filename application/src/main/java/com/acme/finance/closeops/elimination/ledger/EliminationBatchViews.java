package com.acme.finance.closeops.elimination.ledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class EliminationBatchViews {
    private EliminationBatchViews() {}

    public static EliminationBatchView toEliminationBatchView(EliminationBatch item) {
        return new EliminationBatchView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getBatchSize()),
                item.getInvoiceRef(),
                item.getChecksum(),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.isApproved()),
                item.getExternalRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<EliminationBatchView> toEliminationBatchViews(List<EliminationBatch> items) {
        List<EliminationBatchView> views = new ArrayList<>();
        for (EliminationBatch item : items) {
            views.add(toEliminationBatchView(item));
        }
        return views;
    }

    public static double sumEliminationBatchView(EliminationBatchView view) {
        double parsedMaximum = Double.parseDouble(view.maximumText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return parsedMaximum + (double) parsedWindowDays + (double) parsedBatchSize;
    }
}
