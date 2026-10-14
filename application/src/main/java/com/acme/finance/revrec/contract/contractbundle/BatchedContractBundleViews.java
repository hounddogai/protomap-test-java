package com.acme.finance.revrec.contract.contractbundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedContractBundleViews {
    private BatchedContractBundleViews() {}

    public static BatchedContractBundleView toBatchedContractBundleView(BatchedContractBundle item) {
        return new BatchedContractBundleView(
                item.getCode(),
                item.getName(),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getPhone(),
                item.getReviewer(),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedContractBundleView> toBatchedContractBundleViews(List<BatchedContractBundle> items) {
        List<BatchedContractBundleView> views = new ArrayList<>();
        for (BatchedContractBundle item : items) {
            views.add(toBatchedContractBundleView(item));
        }
        return views;
    }

    public static double sumBatchedContractBundleView(BatchedContractBundleView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return parsedMinimum + parsedFxRate + (double) parsedDurationMinutes;
    }
}
