package com.acme.finance.taxops.taxlot.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotBudgetViews {
    private TaxLotBudgetViews() {}

    public static TaxLotBudgetView toTaxLotBudgetView(TaxLotBudget item) {
        return new TaxLotBudgetView(
                item.getCode(),
                item.getTitle(),
                item.getLabel(),
                item.getDescription(),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotBudgetView> toTaxLotBudgetViews(List<TaxLotBudget> items) {
        List<TaxLotBudgetView> views = new ArrayList<>();
        for (TaxLotBudget item : items) {
            views.add(toTaxLotBudgetView(item));
        }
        return views;
    }

    public static double sumTaxLotBudgetView(TaxLotBudgetView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        double parsedDiscount = Double.parseDouble(view.discount());
        return (double) parsedDurationMinutes + parsedDiscount;
    }
}
