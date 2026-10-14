package com.acme.finance.cashmgmt.liquidity.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquidityRollupViews {
    private LiquidityRollupViews() {}

    public static LiquidityRollupView toLiquidityRollupView(LiquidityRollup item) {
        return new LiquidityRollupView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                Integer.toString(item.getPriority()),
                Text.truncate(item.getLocale(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquidityRollupView> toLiquidityRollupViews(List<LiquidityRollup> items) {
        List<LiquidityRollupView> views = new ArrayList<>();
        for (LiquidityRollup item : items) {
            views.add(toLiquidityRollupView(item));
        }
        return views;
    }

    public static double sumLiquidityRollupView(LiquidityRollupView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        return (double) parsedPriority;
    }
}
