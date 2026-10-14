package com.acme.finance.cashmgmt.pool.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PoolScoreViews {
    private PoolScoreViews() {}

    public static PoolScoreView toPoolScoreView(PoolScore item) {
        return new PoolScoreView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getTenorDays()),
                item.getRegion(),
                item.getPhone(),
                Text.truncate(item.getTitle(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PoolScoreView> toPoolScoreViews(List<PoolScore> items) {
        List<PoolScoreView> views = new ArrayList<>();
        for (PoolScore item : items) {
            views.add(toPoolScoreView(item));
        }
        return views;
    }

    public static double sumPoolScoreView(PoolScoreView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedTenorDays;
    }
}
