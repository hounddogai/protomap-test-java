package com.acme.finance.cashmgmt.cashposition.target;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientCashPositionTargetViews {
    private LenientCashPositionTargetViews() {}

    public static LenientCashPositionTargetView toLenientCashPositionTargetView(LenientCashPositionTarget item) {
        return new LenientCashPositionTargetView(
                item.getCode(),
                item.getLabel(),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientCashPositionTargetView> toLenientCashPositionTargetViews(List<LenientCashPositionTarget> items) {
        List<LenientCashPositionTargetView> views = new ArrayList<>();
        for (LenientCashPositionTarget item : items) {
            views.add(toLenientCashPositionTargetView(item));
        }
        return views;
    }

    public static double sumLenientCashPositionTargetView(LenientCashPositionTargetView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        int parsedRetries = Integer.parseInt(view.retries());
        return parsedMargin + (double) parsedBatchSize + (double) parsedRetries;
    }
}
