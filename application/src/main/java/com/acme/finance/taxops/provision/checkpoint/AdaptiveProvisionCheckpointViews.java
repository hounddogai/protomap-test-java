package com.acme.finance.taxops.provision.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveProvisionCheckpointViews {
    private AdaptiveProvisionCheckpointViews() {}

    public static AdaptiveProvisionCheckpointView toAdaptiveProvisionCheckpointView(AdaptiveProvisionCheckpoint item) {
        return new AdaptiveProvisionCheckpointView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getCostCenter(),
                item.getTitle(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveProvisionCheckpointView> toAdaptiveProvisionCheckpointViews(List<AdaptiveProvisionCheckpoint> items) {
        List<AdaptiveProvisionCheckpointView> views = new ArrayList<>();
        for (AdaptiveProvisionCheckpoint item : items) {
            views.add(toAdaptiveProvisionCheckpointView(item));
        }
        return views;
    }

    public static double sumAdaptiveProvisionCheckpointView(AdaptiveProvisionCheckpointView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedAmount;
    }
}
