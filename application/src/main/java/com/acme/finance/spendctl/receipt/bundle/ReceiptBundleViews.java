package com.acme.finance.spendctl.receipt.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReceiptBundleViews {
    private ReceiptBundleViews() {}

    public static ReceiptBundleView toReceiptBundleView(ReceiptBundle item) {
        return new ReceiptBundleView(
                item.getCode(),
                item.getLabel(),
                item.getRegion(),
                item.getCountry(),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReceiptBundleView> toReceiptBundleViews(List<ReceiptBundle> items) {
        List<ReceiptBundleView> views = new ArrayList<>();
        for (ReceiptBundle item : items) {
            views.add(toReceiptBundleView(item));
        }
        return views;
    }

    public static double sumReceiptBundleView(ReceiptBundleView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedAmount;
    }
}
