package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedStandalonePriceClaimViews {
    private BatchedStandalonePriceClaimViews() {}

    public static BatchedStandalonePriceClaimView toBatchedStandalonePriceClaimView(BatchedStandalonePriceClaim item) {
        return new BatchedStandalonePriceClaimView(
                item.getCode(),
                item.getTitle(),
                item.getDescription(),
                item.getCounterparty(),
                item.getReviewer(),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedStandalonePriceClaimView> toBatchedStandalonePriceClaimViews(List<BatchedStandalonePriceClaim> items) {
        List<BatchedStandalonePriceClaimView> views = new ArrayList<>();
        for (BatchedStandalonePriceClaim item : items) {
            views.add(toBatchedStandalonePriceClaimView(item));
        }
        return views;
    }

    public static double sumBatchedStandalonePriceClaimView(BatchedStandalonePriceClaimView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return (double) parsedGraceDays;
    }
}
