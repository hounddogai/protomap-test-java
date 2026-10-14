package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredLiquidityScoreViews {
    private TieredLiquidityScoreViews() {}

    public static TieredLiquidityScoreView toTieredLiquidityScoreView(TieredLiquidityScore item) {
        return new TieredLiquidityScoreView(
                item.getCode(),
                item.getTitle(),
                item.getFiscalPeriod(),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredLiquidityScoreView> toTieredLiquidityScoreViews(List<TieredLiquidityScore> items) {
        List<TieredLiquidityScoreView> views = new ArrayList<>();
        for (TieredLiquidityScore item : items) {
            views.add(toTieredLiquidityScoreView(item));
        }
        return views;
    }

    public static double sumTieredLiquidityScoreView(TieredLiquidityScoreView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        return (double) parsedDurationMinutes + (double) parsedCapacity + (double) parsedBatchSize;
    }
}
