package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultLiquidityRollupViews {
    private DefaultLiquidityRollupViews() {}

    public static DefaultLiquidityRollupView toDefaultLiquidityRollupView(DefaultLiquidityRollup item) {
        return new DefaultLiquidityRollupView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getDurationMinutes()),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultLiquidityRollupView> toDefaultLiquidityRollupViews(List<DefaultLiquidityRollup> items) {
        List<DefaultLiquidityRollupView> views = new ArrayList<>();
        for (DefaultLiquidityRollup item : items) {
            views.add(toDefaultLiquidityRollupView(item));
        }
        return views;
    }

    public static double sumDefaultLiquidityRollupView(DefaultLiquidityRollupView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        return parsedCeiling + (double) parsedSequence + (double) parsedDurationMinutes;
    }
}
