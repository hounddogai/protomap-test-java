package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquidityAdjustmentViews {
    private LiquidityAdjustmentViews() {}

    public static LiquidityAdjustmentView toLiquidityAdjustmentView(LiquidityAdjustment item) {
        return new LiquidityAdjustmentView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getTitle(),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquidityAdjustmentView> toLiquidityAdjustmentViews(List<LiquidityAdjustment> items) {
        List<LiquidityAdjustmentView> views = new ArrayList<>();
        for (LiquidityAdjustment item : items) {
            views.add(toLiquidityAdjustmentView(item));
        }
        return views;
    }

    public static double sumLiquidityAdjustmentView(LiquidityAdjustmentView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedTaxRate + parsedPrincipal + parsedFloorValue;
    }
}
