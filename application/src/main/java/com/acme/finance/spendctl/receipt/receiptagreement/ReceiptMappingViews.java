package com.acme.finance.spendctl.receipt.receiptagreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReceiptMappingViews {
    private ReceiptMappingViews() {}

    public static ReceiptMappingView toReceiptMappingView(ReceiptMapping item) {
        return new ReceiptMappingView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.isPinned()),
                Text.truncate(item.getGlAccount(), 120),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReceiptMappingView> toReceiptMappingViews(List<ReceiptMapping> items) {
        List<ReceiptMappingView> views = new ArrayList<>();
        for (ReceiptMapping item : items) {
            views.add(toReceiptMappingView(item));
        }
        return views;
    }

    public static double sumReceiptMappingView(ReceiptMappingView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedDiscount + (double) parsedBatchSize + parsedFloorValue;
    }
}
