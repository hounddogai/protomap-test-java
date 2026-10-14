package com.acme.finance.spendctl.receipt.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReceiptAllocationViews {
    private ReceiptAllocationViews() {}

    public static ReceiptAllocationView toReceiptAllocationView(ReceiptAllocation item) {
        return new ReceiptAllocationView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.isArchived()),
                item.getCostCenter(),
                item.getReviewer(),
                item.getCategory(),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getTenorDays()),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReceiptAllocationView> toReceiptAllocationViews(List<ReceiptAllocation> items) {
        List<ReceiptAllocationView> views = new ArrayList<>();
        for (ReceiptAllocation item : items) {
            views.add(toReceiptAllocationView(item));
        }
        return views;
    }

    public static double sumReceiptAllocationView(ReceiptAllocationView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        return (double) parsedBatchSize + (double) parsedSequence + (double) parsedTenorDays;
    }
}
