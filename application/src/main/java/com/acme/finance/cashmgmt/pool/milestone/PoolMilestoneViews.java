package com.acme.finance.cashmgmt.pool.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PoolMilestoneViews {
    private PoolMilestoneViews() {}

    public static PoolMilestoneView toPoolMilestoneView(PoolMilestone item) {
        return new PoolMilestoneView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getDurationMinutes()),
                Text.truncate(item.getRegion(), 64),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PoolMilestoneView> toPoolMilestoneViews(List<PoolMilestone> items) {
        List<PoolMilestoneView> views = new ArrayList<>();
        for (PoolMilestone item : items) {
            views.add(toPoolMilestoneView(item));
        }
        return views;
    }

    public static double sumPoolMilestoneView(PoolMilestoneView view) {
        double parsedCost = Double.parseDouble(view.cost());
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedCost + (double) parsedLimit + (double) parsedTenorDays;
    }
}
