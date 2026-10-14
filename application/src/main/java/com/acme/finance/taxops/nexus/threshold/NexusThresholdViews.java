package com.acme.finance.taxops.nexus.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NexusThresholdViews {
    private NexusThresholdViews() {}

    public static NexusThresholdView toNexusThresholdView(NexusThreshold item) {
        return new NexusThresholdView(
                item.getCode(),
                item.getLabel(),
                item.getTimezone(),
                item.getChecksum(),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NexusThresholdView> toNexusThresholdViews(List<NexusThreshold> items) {
        List<NexusThresholdView> views = new ArrayList<>();
        for (NexusThreshold item : items) {
            views.add(toNexusThresholdView(item));
        }
        return views;
    }

    public static double sumNexusThresholdView(NexusThresholdView view) {
        double parsedScore = Double.parseDouble(view.score());
        return parsedScore;
    }
}
