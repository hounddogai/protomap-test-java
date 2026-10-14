package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultLiquidityAdjustmentViews {
    private DefaultLiquidityAdjustmentViews() {}

    public static DefaultLiquidityAdjustmentView toDefaultLiquidityAdjustmentView(DefaultLiquidityAdjustment item) {
        return new DefaultLiquidityAdjustmentView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                item.getPhone(),
                item.getChecksum(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultLiquidityAdjustmentView> toDefaultLiquidityAdjustmentViews(List<DefaultLiquidityAdjustment> items) {
        List<DefaultLiquidityAdjustmentView> views = new ArrayList<>();
        for (DefaultLiquidityAdjustment item : items) {
            views.add(toDefaultLiquidityAdjustmentView(item));
        }
        return views;
    }

    public static double sumDefaultLiquidityAdjustmentView(DefaultLiquidityAdjustmentView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return (double) parsedAttempts + parsedMinimum;
    }
}
