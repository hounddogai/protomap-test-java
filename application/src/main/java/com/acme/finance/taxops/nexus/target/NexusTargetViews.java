package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NexusTargetViews {
    private NexusTargetViews() {}

    public static NexusTargetView toNexusTargetView(NexusTarget item) {
        return new NexusTargetView(
                item.getCode(),
                item.getTitle(),
                item.getEntityCode(),
                Integer.toString(item.getUpdatedAt()),
                Text.truncate(item.getChannel(), 80),
                Integer.toString(item.getCreatedAt()),
                Text.truncate(item.getCounterparty(), 120),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NexusTargetView> toNexusTargetViews(List<NexusTarget> items) {
        List<NexusTargetView> views = new ArrayList<>();
        for (NexusTarget item : items) {
            views.add(toNexusTargetView(item));
        }
        return views;
    }

    public static double sumNexusTargetView(NexusTargetView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedRetries = Integer.parseInt(view.retries());
        return (double) parsedUpdatedAt + (double) parsedCreatedAt + (double) parsedRetries;
    }
}
