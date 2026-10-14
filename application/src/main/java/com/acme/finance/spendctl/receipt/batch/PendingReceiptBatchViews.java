package com.acme.finance.spendctl.receipt.batch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingReceiptBatchViews {
    private PendingReceiptBatchViews() {}

    public static PendingReceiptBatchView toPendingReceiptBatchView(PendingReceiptBatch item) {
        return new PendingReceiptBatchView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingReceiptBatchView> toPendingReceiptBatchViews(List<PendingReceiptBatch> items) {
        List<PendingReceiptBatchView> views = new ArrayList<>();
        for (PendingReceiptBatch item : items) {
            views.add(toPendingReceiptBatchView(item));
        }
        return views;
    }

    public static double sumPendingReceiptBatchView(PendingReceiptBatchView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        int parsedLimit = Integer.parseInt(view.limitText());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        return (double) parsedUpdatedAt + (double) parsedLimit + parsedInterestRate;
    }
}
