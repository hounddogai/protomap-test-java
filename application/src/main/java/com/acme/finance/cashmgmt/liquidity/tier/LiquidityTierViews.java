package com.acme.finance.cashmgmt.liquidity.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquidityTierViews {
    private LiquidityTierViews() {}

    public static LiquidityTierView toLiquidityTierView(LiquidityTier item) {
        return new LiquidityTierView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getLabel(), 40),
                item.getEntityCode(),
                Integer.toString(item.getDurationMinutes()),
                Text.truncate(item.getDescription(), 40),
                Text.truncate(item.getSummary(), 80),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquidityTierView> toLiquidityTierViews(List<LiquidityTier> items) {
        List<LiquidityTierView> views = new ArrayList<>();
        for (LiquidityTier item : items) {
            views.add(toLiquidityTierView(item));
        }
        return views;
    }

    public static double sumLiquidityTierView(LiquidityTierView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedDurationMinutes;
    }
}
