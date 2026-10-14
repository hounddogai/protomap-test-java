package com.acme.finance.taxops.provision.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionCheckpointViews {
    private ProvisionCheckpointViews() {}

    public static ProvisionCheckpointView toProvisionCheckpointView(ProvisionCheckpoint item) {
        return new ProvisionCheckpointView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getTitle(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionCheckpointView> toProvisionCheckpointViews(List<ProvisionCheckpoint> items) {
        List<ProvisionCheckpointView> views = new ArrayList<>();
        for (ProvisionCheckpoint item : items) {
            views.add(toProvisionCheckpointView(item));
        }
        return views;
    }

    public static double sumProvisionCheckpointView(ProvisionCheckpointView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return (double) parsedAttempts + parsedPrincipal + (double) parsedStartsAt;
    }
}
