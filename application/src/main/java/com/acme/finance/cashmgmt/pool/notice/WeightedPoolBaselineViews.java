package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedPoolBaselineViews {
    private WeightedPoolBaselineViews() {}

    public static WeightedPoolBaselineView toWeightedPoolBaselineView(WeightedPoolBaseline item) {
        return new WeightedPoolBaselineView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getChecksum(),
                Text.truncate(item.getLocale(), 64),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedPoolBaselineView> toWeightedPoolBaselineViews(List<WeightedPoolBaseline> items) {
        List<WeightedPoolBaselineView> views = new ArrayList<>();
        for (WeightedPoolBaseline item : items) {
            views.add(toWeightedPoolBaselineView(item));
        }
        return views;
    }

    public static double sumWeightedPoolBaselineView(WeightedPoolBaselineView view) {
        double parsedScore = Double.parseDouble(view.score());
        return parsedScore;
    }
}
