package com.acme.finance.cashmgmt.liquidity.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalLiquidityMetricViews {
    private SeasonalLiquidityMetricViews() {}

    public static SeasonalLiquidityMetricView toSeasonalLiquidityMetricView(SeasonalLiquidityMetric item) {
        return new SeasonalLiquidityMetricView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalLiquidityMetricView> toSeasonalLiquidityMetricViews(List<SeasonalLiquidityMetric> items) {
        List<SeasonalLiquidityMetricView> views = new ArrayList<>();
        for (SeasonalLiquidityMetric item : items) {
            views.add(toSeasonalLiquidityMetricView(item));
        }
        return views;
    }

    public static double sumSeasonalLiquidityMetricView(SeasonalLiquidityMetricView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return parsedPrincipal + (double) parsedTenorDays + (double) parsedUpdatedAt;
    }
}
