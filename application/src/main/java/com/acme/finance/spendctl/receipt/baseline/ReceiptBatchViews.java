package com.acme.finance.spendctl.receipt.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReceiptBatchViews {
    private ReceiptBatchViews() {}

    public static ReceiptBatchView toReceiptBatchView(ReceiptBatch item) {
        return new ReceiptBatchView(
                item.getCode(),
                item.getTitle(),
                item.getTimezone(),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getValueDate()),
                Text.truncate(item.getSource(), 80),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReceiptBatchView> toReceiptBatchViews(List<ReceiptBatch> items) {
        List<ReceiptBatchView> views = new ArrayList<>();
        for (ReceiptBatch item : items) {
            views.add(toReceiptBatchView(item));
        }
        return views;
    }

    public static double sumReceiptBatchView(ReceiptBatchView view) {
        double parsedDiscount = Double.parseDouble(view.discountText());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedExposure = Double.parseDouble(view.exposure());
        return parsedDiscount + (double) parsedValueDate + parsedExposure;
    }
}
