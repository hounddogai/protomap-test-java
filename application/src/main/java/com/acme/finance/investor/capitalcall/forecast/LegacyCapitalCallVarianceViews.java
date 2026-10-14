package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyCapitalCallVarianceViews {
    private LegacyCapitalCallVarianceViews() {}

    public static LegacyCapitalCallVarianceView toLegacyCapitalCallVarianceView(LegacyCapitalCallVariance item) {
        return new LegacyCapitalCallVarianceView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getCounterparty(),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyCapitalCallVarianceView> toLegacyCapitalCallVarianceViews(List<LegacyCapitalCallVariance> items) {
        List<LegacyCapitalCallVarianceView> views = new ArrayList<>();
        for (LegacyCapitalCallVariance item : items) {
            views.add(toLegacyCapitalCallVarianceView(item));
        }
        return views;
    }

    public static double sumLegacyCapitalCallVarianceView(LegacyCapitalCallVarianceView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return (double) parsedAttempts + parsedDiscount + parsedMinimum;
    }
}
