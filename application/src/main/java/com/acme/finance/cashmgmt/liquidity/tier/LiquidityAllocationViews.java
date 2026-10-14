package com.acme.finance.cashmgmt.liquidity.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquidityAllocationViews {
    private LiquidityAllocationViews() {}

    public static LiquidityAllocationView toLiquidityAllocationView(LiquidityAllocation item) {
        return new LiquidityAllocationView(
                item.getCode(),
                item.getName(),
                item.getLocale(),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquidityAllocationView> toLiquidityAllocationViews(List<LiquidityAllocation> items) {
        List<LiquidityAllocationView> views = new ArrayList<>();
        for (LiquidityAllocation item : items) {
            views.add(toLiquidityAllocationView(item));
        }
        return views;
    }

    public static double sumLiquidityAllocationView(LiquidityAllocationView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return parsedAmount + (double) parsedExpiresAt;
    }
}
