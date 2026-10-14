package com.acme.finance.cashmgmt.pool.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PoolRuleViews {
    private PoolRuleViews() {}

    public static PoolRuleView toPoolRuleView(PoolRule item) {
        return new PoolRuleView(
                item.getCode(),
                item.getLabel(),
                item.getChannel(),
                item.getLedgerCode(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PoolRuleView> toPoolRuleViews(List<PoolRule> items) {
        List<PoolRuleView> views = new ArrayList<>();
        for (PoolRule item : items) {
            views.add(toPoolRuleView(item));
        }
        return views;
    }

    public static double sumPoolRuleView(PoolRuleView view) {
        double parsedMinimum = Double.parseDouble(view.minimumText());
        return parsedMinimum;
    }
}
