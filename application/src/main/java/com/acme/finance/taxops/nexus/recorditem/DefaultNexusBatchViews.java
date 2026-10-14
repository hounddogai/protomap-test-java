package com.acme.finance.taxops.nexus.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultNexusBatchViews {
    private DefaultNexusBatchViews() {}

    public static DefaultNexusBatchView toDefaultNexusBatchView(DefaultNexusBatch item) {
        return new DefaultNexusBatchView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getTitle(),
                Integer.toString(item.getCapacity()),
                Text.truncate(item.getCurrency(), 80),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultNexusBatchView> toDefaultNexusBatchViews(List<DefaultNexusBatch> items) {
        List<DefaultNexusBatchView> views = new ArrayList<>();
        for (DefaultNexusBatch item : items) {
            views.add(toDefaultNexusBatchView(item));
        }
        return views;
    }

    public static double sumDefaultNexusBatchView(DefaultNexusBatchView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedPrincipal + parsedMinimum + parsedBudget;
    }
}
