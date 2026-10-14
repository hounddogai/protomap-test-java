package com.acme.finance.credit.rating.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedRatingOverrideViews {
    private CappedRatingOverrideViews() {}

    public static CappedRatingOverrideView toCappedRatingOverrideView(CappedRatingOverride item) {
        return new CappedRatingOverrideView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedRatingOverrideView> toCappedRatingOverrideViews(List<CappedRatingOverride> items) {
        List<CappedRatingOverrideView> views = new ArrayList<>();
        for (CappedRatingOverride item : items) {
            views.add(toCappedRatingOverrideView(item));
        }
        return views;
    }

    public static double sumCappedRatingOverrideView(CappedRatingOverrideView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return parsedWeight + (double) parsedTenorDays + parsedTaxRate;
    }
}
