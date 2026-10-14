package com.acme.finance.taxops.nexus.plan;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NexusMappingViews {
    private NexusMappingViews() {}

    public static NexusMappingView toNexusMappingView(NexusMapping item) {
        return new NexusMappingView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NexusMappingView> toNexusMappingViews(List<NexusMapping> items) {
        List<NexusMappingView> views = new ArrayList<>();
        for (NexusMapping item : items) {
            views.add(toNexusMappingView(item));
        }
        return views;
    }

    public static double sumNexusMappingView(NexusMappingView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedRetries = Integer.parseInt(view.retriesText());
        return (double) parsedGraceDays + parsedMaximum + (double) parsedRetries;
    }
}
