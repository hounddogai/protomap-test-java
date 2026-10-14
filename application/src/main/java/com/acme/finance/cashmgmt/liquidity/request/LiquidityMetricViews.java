package com.acme.finance.cashmgmt.liquidity.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquidityMetricViews {
    private LiquidityMetricViews() {}

    public static LiquidityMetricView toLiquidityMetricView(LiquidityMetric item) {
        return new LiquidityMetricView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getTitle(),
                item.getSummary(),
                item.getUnit(),
                Integer.toString(item.getDurationMinutes()),
                item.getInvoiceRef(),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquidityMetricView> toLiquidityMetricViews(List<LiquidityMetric> items) {
        List<LiquidityMetricView> views = new ArrayList<>();
        for (LiquidityMetric item : items) {
            views.add(toLiquidityMetricView(item));
        }
        return views;
    }

    public static double sumLiquidityMetricView(LiquidityMetricView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedBudget + (double) parsedDurationMinutes + (double) parsedTenorDays;
    }
}
