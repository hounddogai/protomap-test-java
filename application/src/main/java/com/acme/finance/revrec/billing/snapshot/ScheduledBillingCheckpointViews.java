package com.acme.finance.revrec.billing.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledBillingCheckpointViews {
    private ScheduledBillingCheckpointViews() {}

    public static ScheduledBillingCheckpointView toScheduledBillingCheckpointView(ScheduledBillingCheckpoint item) {
        return new ScheduledBillingCheckpointView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Text.truncate(item.getSegment(), 120),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getExpiresAt()),
                Text.truncate(item.getLocale(), 64),
                item.getSummary(),
                String.valueOf(item.isPinned()),
                item.getCategory(),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledBillingCheckpointView> toScheduledBillingCheckpointViews(List<ScheduledBillingCheckpoint> items) {
        List<ScheduledBillingCheckpointView> views = new ArrayList<>();
        for (ScheduledBillingCheckpoint item : items) {
            views.add(toScheduledBillingCheckpointView(item));
        }
        return views;
    }

    public static double sumScheduledBillingCheckpointView(ScheduledBillingCheckpointView view) {
        int parsedLimit = Integer.parseInt(view.limitText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedRetries = Integer.parseInt(view.retries());
        return (double) parsedLimit + (double) parsedExpiresAt + (double) parsedRetries;
    }
}
