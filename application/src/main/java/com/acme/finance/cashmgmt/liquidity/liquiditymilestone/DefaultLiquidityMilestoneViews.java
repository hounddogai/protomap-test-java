package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultLiquidityMilestoneViews {
    private DefaultLiquidityMilestoneViews() {}

    public static DefaultLiquidityMilestoneView toDefaultLiquidityMilestoneView(DefaultLiquidityMilestone item) {
        return new DefaultLiquidityMilestoneView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultLiquidityMilestoneView> toDefaultLiquidityMilestoneViews(List<DefaultLiquidityMilestone> items) {
        List<DefaultLiquidityMilestoneView> views = new ArrayList<>();
        for (DefaultLiquidityMilestone item : items) {
            views.add(toDefaultLiquidityMilestoneView(item));
        }
        return views;
    }

    public static double sumDefaultLiquidityMilestoneView(DefaultLiquidityMilestoneView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedCost = Double.parseDouble(view.cost());
        return (double) parsedCreatedAt + (double) parsedStartsAt + parsedCost;
    }
}
