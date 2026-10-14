package com.acme.finance.investor.nav.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedNavEntryViews {
    private WeightedNavEntryViews() {}

    public static WeightedNavEntryView toWeightedNavEntryView(WeightedNavEntry item) {
        return new WeightedNavEntryView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Text.truncate(item.getFiscalPeriod(), 120),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedNavEntryView> toWeightedNavEntryViews(List<WeightedNavEntry> items) {
        List<WeightedNavEntryView> views = new ArrayList<>();
        for (WeightedNavEntry item : items) {
            views.add(toWeightedNavEntryView(item));
        }
        return views;
    }

    public static double sumWeightedNavEntryView(WeightedNavEntryView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedQuantity + parsedTaxRate;
    }
}
