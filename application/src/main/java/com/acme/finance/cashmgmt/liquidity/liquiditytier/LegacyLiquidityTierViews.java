package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyLiquidityTierViews {
    private LegacyLiquidityTierViews() {}

    public static LegacyLiquidityTierView toLegacyLiquidityTierView(LegacyLiquidityTier item) {
        return new LegacyLiquidityTierView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                Integer.toString(item.getBookingDate()),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyLiquidityTierView> toLegacyLiquidityTierViews(List<LegacyLiquidityTier> items) {
        List<LegacyLiquidityTierView> views = new ArrayList<>();
        for (LegacyLiquidityTier item : items) {
            views.add(toLegacyLiquidityTierView(item));
        }
        return views;
    }

    public static double sumLegacyLiquidityTierView(LegacyLiquidityTierView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedBookingDate + parsedBudget + parsedTaxRate;
    }
}
