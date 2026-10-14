package com.acme.finance.cashmgmt.liquidity.overrideitem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquidityOverrideViews {
    private LiquidityOverrideViews() {}

    public static LiquidityOverrideView toLiquidityOverrideView(LiquidityOverride item) {
        return new LiquidityOverrideView(
                item.getCode(),
                item.getTitle(),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquidityOverrideView> toLiquidityOverrideViews(List<LiquidityOverride> items) {
        List<LiquidityOverrideView> views = new ArrayList<>();
        for (LiquidityOverride item : items) {
            views.add(toLiquidityOverrideView(item));
        }
        return views;
    }

    public static double sumLiquidityOverrideView(LiquidityOverrideView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return parsedBudget + (double) parsedGraceDays;
    }
}
