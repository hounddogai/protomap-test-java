package com.acme.finance.cashmgmt.pool.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PoolBaselineViews {
    private PoolBaselineViews() {}

    public static PoolBaselineView toPoolBaselineView(PoolBaseline item) {
        return new PoolBaselineView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Text.truncate(item.getFiscalPeriod(), 120),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PoolBaselineView> toPoolBaselineViews(List<PoolBaseline> items) {
        List<PoolBaselineView> views = new ArrayList<>();
        for (PoolBaseline item : items) {
            views.add(toPoolBaselineView(item));
        }
        return views;
    }

    public static double sumPoolBaselineView(PoolBaselineView view) {
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        double parsedMargin = Double.parseDouble(view.margin());
        return (double) parsedValueDate + parsedMargin;
    }
}
