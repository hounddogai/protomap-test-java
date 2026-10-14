package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyLiquidityAllocationViews {
    private LegacyLiquidityAllocationViews() {}

    public static LegacyLiquidityAllocationView toLegacyLiquidityAllocationView(LegacyLiquidityAllocation item) {
        return new LegacyLiquidityAllocationView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyLiquidityAllocationView> toLegacyLiquidityAllocationViews(List<LegacyLiquidityAllocation> items) {
        List<LegacyLiquidityAllocationView> views = new ArrayList<>();
        for (LegacyLiquidityAllocation item : items) {
            views.add(toLegacyLiquidityAllocationView(item));
        }
        return views;
    }

    public static double sumLegacyLiquidityAllocationView(LegacyLiquidityAllocationView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedCost = Double.parseDouble(view.cost());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedMargin + parsedCost + parsedInterestRate;
    }
}
