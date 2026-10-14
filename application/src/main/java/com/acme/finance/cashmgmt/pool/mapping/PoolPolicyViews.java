package com.acme.finance.cashmgmt.pool.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PoolPolicyViews {
    private PoolPolicyViews() {}

    public static PoolPolicyView toPoolPolicyView(PoolPolicy item) {
        return new PoolPolicyView(
                item.getCode(),
                item.getTitle(),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getBatchSize()),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getChannel(),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PoolPolicyView> toPoolPolicyViews(List<PoolPolicy> items) {
        List<PoolPolicyView> views = new ArrayList<>();
        for (PoolPolicy item : items) {
            views.add(toPoolPolicyView(item));
        }
        return views;
    }

    public static double sumPoolPolicyView(PoolPolicyView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedBatchSize + parsedMaximum + parsedWeight;
    }
}
