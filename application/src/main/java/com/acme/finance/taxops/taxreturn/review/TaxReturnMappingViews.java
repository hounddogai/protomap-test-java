package com.acme.finance.taxops.taxreturn.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnMappingViews {
    private TaxReturnMappingViews() {}

    public static TaxReturnMappingView toTaxReturnMappingView(TaxReturnMapping item) {
        return new TaxReturnMappingView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.isPinned()),
                Text.truncate(item.getCountry(), 120),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnMappingView> toTaxReturnMappingViews(List<TaxReturnMapping> items) {
        List<TaxReturnMappingView> views = new ArrayList<>();
        for (TaxReturnMapping item : items) {
            views.add(toTaxReturnMappingView(item));
        }
        return views;
    }

    public static double sumTaxReturnMappingView(TaxReturnMappingView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        double parsedBudget = Double.parseDouble(view.budgetText());
        return parsedWeight + (double) parsedUpdatedAt + parsedBudget;
    }
}
