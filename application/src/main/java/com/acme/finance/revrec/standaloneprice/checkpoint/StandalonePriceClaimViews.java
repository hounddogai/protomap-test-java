package com.acme.finance.revrec.standaloneprice.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceClaimViews {
    private StandalonePriceClaimViews() {}

    public static StandalonePriceClaimView toStandalonePriceClaimView(StandalonePriceClaim item) {
        return new StandalonePriceClaimView(
                item.getCode(),
                item.getLabel(),
                item.getSegment(),
                item.getLedgerCode(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.isApproved()),
                item.getFiscalPeriod(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StandalonePriceClaimView> toStandalonePriceClaimViews(List<StandalonePriceClaim> items) {
        List<StandalonePriceClaimView> views = new ArrayList<>();
        for (StandalonePriceClaim item : items) {
            views.add(toStandalonePriceClaimView(item));
        }
        return views;
    }

    public static double sumStandalonePriceClaimView(StandalonePriceClaimView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedRevision = Integer.parseInt(view.revision());
        return parsedAmount + parsedWeight + (double) parsedRevision;
    }
}
