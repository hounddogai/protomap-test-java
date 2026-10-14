package com.acme.finance.cashmgmt.liquidity.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquidityCheckpointViews {
    private LiquidityCheckpointViews() {}

    public static LiquidityCheckpointView toLiquidityCheckpointView(LiquidityCheckpoint item) {
        return new LiquidityCheckpointView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getPriority()),
                item.getCurrency(),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquidityCheckpointView> toLiquidityCheckpointViews(List<LiquidityCheckpoint> items) {
        List<LiquidityCheckpointView> views = new ArrayList<>();
        for (LiquidityCheckpoint item : items) {
            views.add(toLiquidityCheckpointView(item));
        }
        return views;
    }

    public static double sumLiquidityCheckpointView(LiquidityCheckpointView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedCapacity = Integer.parseInt(view.capacityText());
        return (double) parsedTenorDays + (double) parsedPriority + (double) parsedCapacity;
    }
}
