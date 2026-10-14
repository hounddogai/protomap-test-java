package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquidityRuleViews {
    private LiquidityRuleViews() {}

    public static LiquidityRuleView toLiquidityRuleView(LiquidityRule item) {
        return new LiquidityRuleView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getQuantity()),
                item.getSource(),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquidityRuleView> toLiquidityRuleViews(List<LiquidityRule> items) {
        List<LiquidityRuleView> views = new ArrayList<>();
        for (LiquidityRule item : items) {
            views.add(toLiquidityRuleView(item));
        }
        return views;
    }

    public static double sumLiquidityRuleView(LiquidityRuleView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedQuantity;
    }
}
