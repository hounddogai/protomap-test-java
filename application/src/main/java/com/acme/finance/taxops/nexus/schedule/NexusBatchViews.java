package com.acme.finance.taxops.nexus.schedule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NexusBatchViews {
    private NexusBatchViews() {}

    public static NexusBatchView toNexusBatchView(NexusBatch item) {
        return new NexusBatchView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getPhone(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NexusBatchView> toNexusBatchViews(List<NexusBatch> items) {
        List<NexusBatchView> views = new ArrayList<>();
        for (NexusBatch item : items) {
            views.add(toNexusBatchView(item));
        }
        return views;
    }

    public static double sumNexusBatchView(NexusBatchView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedCost = Double.parseDouble(view.cost());
        return parsedExposure + (double) parsedRetries + parsedCost;
    }
}
