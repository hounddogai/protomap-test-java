package com.acme.finance.cashmgmt.liquidity.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquidityMilestoneViews {
    private LiquidityMilestoneViews() {}

    public static LiquidityMilestoneView toLiquidityMilestoneView(LiquidityMilestone item) {
        return new LiquidityMilestoneView(
                item.getCode(),
                item.getTitle(),
                item.getLocale(),
                item.getCategory(),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getBatchSize()),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquidityMilestoneView> toLiquidityMilestoneViews(List<LiquidityMilestone> items) {
        List<LiquidityMilestoneView> views = new ArrayList<>();
        for (LiquidityMilestone item : items) {
            views.add(toLiquidityMilestoneView(item));
        }
        return views;
    }

    public static double sumLiquidityMilestoneView(LiquidityMilestoneView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        double parsedRate = Double.parseDouble(view.rateText());
        double parsedAmount = Double.parseDouble(view.amountText());
        return (double) parsedUpdatedAt + parsedRate + parsedAmount;
    }
}
