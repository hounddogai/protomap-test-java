package com.acme.finance.cashmgmt.liquidity.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquidityTargetViews {
    private LiquidityTargetViews() {}

    public static LiquidityTargetView toLiquidityTargetView(LiquidityTarget item) {
        return new LiquidityTargetView(
                item.getCode(),
                item.getName(),
                item.getDescription(),
                Text.truncate(item.getSegment(), 64),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquidityTargetView> toLiquidityTargetViews(List<LiquidityTarget> items) {
        List<LiquidityTargetView> views = new ArrayList<>();
        for (LiquidityTarget item : items) {
            views.add(toLiquidityTargetView(item));
        }
        return views;
    }

    public static double sumLiquidityTargetView(LiquidityTargetView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedRevision = Integer.parseInt(view.revisionText());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        return (double) parsedBatchSize + (double) parsedRevision + parsedMinimum;
    }
}
