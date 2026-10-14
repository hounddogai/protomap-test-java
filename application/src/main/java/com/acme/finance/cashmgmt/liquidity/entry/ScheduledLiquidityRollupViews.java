package com.acme.finance.cashmgmt.liquidity.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledLiquidityRollupViews {
    private ScheduledLiquidityRollupViews() {}

    public static ScheduledLiquidityRollupView toScheduledLiquidityRollupView(ScheduledLiquidityRollup item) {
        return new ScheduledLiquidityRollupView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getTenorDays()),
                Text.truncate(item.getCountry(), 80),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledLiquidityRollupView> toScheduledLiquidityRollupViews(List<ScheduledLiquidityRollup> items) {
        List<ScheduledLiquidityRollupView> views = new ArrayList<>();
        for (ScheduledLiquidityRollup item : items) {
            views.add(toScheduledLiquidityRollupView(item));
        }
        return views;
    }

    public static double sumScheduledLiquidityRollupView(ScheduledLiquidityRollupView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return (double) parsedPriority + (double) parsedTenorDays + parsedPrincipal;
    }
}
