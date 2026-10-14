package com.acme.finance.taxops.taxlot.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotTierViews {
    private TaxLotTierViews() {}

    public static TaxLotTierView toTaxLotTierView(TaxLotTier item) {
        return new TaxLotTierView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getChannel(),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotTierView> toTaxLotTierViews(List<TaxLotTier> items) {
        List<TaxLotTierView> views = new ArrayList<>();
        for (TaxLotTier item : items) {
            views.add(toTaxLotTierView(item));
        }
        return views;
    }

    public static double sumTaxLotTierView(TaxLotTierView view) {
        double parsedRate = Double.parseDouble(view.rateText());
        return parsedRate;
    }
}
