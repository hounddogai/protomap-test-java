package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalLiquidityExceptionViews {
    private RegionalLiquidityExceptionViews() {}

    public static RegionalLiquidityExceptionView toRegionalLiquidityExceptionView(RegionalLiquidityException item) {
        return new RegionalLiquidityExceptionView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getBatchSize()),
                item.getReviewer(),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalLiquidityExceptionView> toRegionalLiquidityExceptionViews(List<RegionalLiquidityException> items) {
        List<RegionalLiquidityExceptionView> views = new ArrayList<>();
        for (RegionalLiquidityException item : items) {
            views.add(toRegionalLiquidityExceptionView(item));
        }
        return views;
    }

    public static double sumRegionalLiquidityExceptionView(RegionalLiquidityExceptionView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedBatchSize + (double) parsedRevision;
    }
}
