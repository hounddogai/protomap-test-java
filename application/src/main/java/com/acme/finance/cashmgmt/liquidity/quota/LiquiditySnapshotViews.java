package com.acme.finance.cashmgmt.liquidity.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquiditySnapshotViews {
    private LiquiditySnapshotViews() {}

    public static LiquiditySnapshotView toLiquiditySnapshotView(LiquiditySnapshot item) {
        return new LiquiditySnapshotView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getUnit(),
                item.getCostCenter(),
                Text.truncate(item.getRegion(), 40),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquiditySnapshotView> toLiquiditySnapshotViews(List<LiquiditySnapshot> items) {
        List<LiquiditySnapshotView> views = new ArrayList<>();
        for (LiquiditySnapshot item : items) {
            views.add(toLiquiditySnapshotView(item));
        }
        return views;
    }

    public static double sumLiquiditySnapshotView(LiquiditySnapshotView view) {
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        return (double) parsedValueDate + parsedPrincipal + parsedFxRate;
    }
}
