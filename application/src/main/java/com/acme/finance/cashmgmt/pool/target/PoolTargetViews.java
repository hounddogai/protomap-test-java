package com.acme.finance.cashmgmt.pool.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PoolTargetViews {
    private PoolTargetViews() {}

    public static PoolTargetView toPoolTargetView(PoolTarget item) {
        return new PoolTargetView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getBatchSize()),
                item.getLedgerCode(),
                Text.truncate(item.getGlAccount(), 80),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PoolTargetView> toPoolTargetViews(List<PoolTarget> items) {
        List<PoolTargetView> views = new ArrayList<>();
        for (PoolTarget item : items) {
            views.add(toPoolTargetView(item));
        }
        return views;
    }

    public static double sumPoolTargetView(PoolTargetView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return (double) parsedExpiresAt + parsedThreshold + (double) parsedBatchSize;
    }
}
