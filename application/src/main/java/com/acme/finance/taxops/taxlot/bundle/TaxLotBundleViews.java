package com.acme.finance.taxops.taxlot.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotBundleViews {
    private TaxLotBundleViews() {}

    public static TaxLotBundleView toTaxLotBundleView(TaxLotBundle item) {
        return new TaxLotBundleView(
                item.getCode(),
                item.getTitle(),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.isVisible()),
                item.getFiscalPeriod(),
                Integer.toString(item.getBatchSize()),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotBundleView> toTaxLotBundleViews(List<TaxLotBundle> items) {
        List<TaxLotBundleView> views = new ArrayList<>();
        for (TaxLotBundle item : items) {
            views.add(toTaxLotBundleView(item));
        }
        return views;
    }

    public static double sumTaxLotBundleView(TaxLotBundleView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return (double) parsedCreatedAt + (double) parsedAttempts + (double) parsedBatchSize;
    }
}
