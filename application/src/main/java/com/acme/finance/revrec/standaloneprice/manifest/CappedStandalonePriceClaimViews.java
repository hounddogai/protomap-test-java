package com.acme.finance.revrec.standaloneprice.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedStandalonePriceClaimViews {
    private CappedStandalonePriceClaimViews() {}

    public static CappedStandalonePriceClaimView toCappedStandalonePriceClaimView(CappedStandalonePriceClaim item) {
        return new CappedStandalonePriceClaimView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getStartsAt()),
                item.getSummary(),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getEntityCode(),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedStandalonePriceClaimView> toCappedStandalonePriceClaimViews(List<CappedStandalonePriceClaim> items) {
        List<CappedStandalonePriceClaimView> views = new ArrayList<>();
        for (CappedStandalonePriceClaim item : items) {
            views.add(toCappedStandalonePriceClaimView(item));
        }
        return views;
    }

    public static double sumCappedStandalonePriceClaimView(CappedStandalonePriceClaimView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        double parsedDiscount = Double.parseDouble(view.discount());
        return (double) parsedStartsAt + parsedDiscount;
    }
}
