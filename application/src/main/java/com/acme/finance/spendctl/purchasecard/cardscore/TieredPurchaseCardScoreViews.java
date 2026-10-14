package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredPurchaseCardScoreViews {
    private TieredPurchaseCardScoreViews() {}

    public static TieredPurchaseCardScoreView toTieredPurchaseCardScoreView(TieredPurchaseCardScore item) {
        return new TieredPurchaseCardScoreView(
                item.getCode(),
                item.getLabel(),
                item.getExternalRef(),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getEndsAt()),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getSegment(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getValueDate()),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredPurchaseCardScoreView> toTieredPurchaseCardScoreViews(List<TieredPurchaseCardScore> items) {
        List<TieredPurchaseCardScoreView> views = new ArrayList<>();
        for (TieredPurchaseCardScore item : items) {
            views.add(toTieredPurchaseCardScoreView(item));
        }
        return views;
    }

    public static double sumTieredPurchaseCardScoreView(TieredPurchaseCardScoreView view) {
        int parsedRetries = Integer.parseInt(view.retriesText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        return (double) parsedRetries + (double) parsedEndsAt + parsedTaxRate;
    }
}
