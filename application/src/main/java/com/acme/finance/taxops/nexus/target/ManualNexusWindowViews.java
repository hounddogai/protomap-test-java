package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualNexusWindowViews {
    private ManualNexusWindowViews() {}

    public static ManualNexusWindowView toManualNexusWindowView(ManualNexusWindow item) {
        return new ManualNexusWindowView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.isArchived()),
                Text.truncate(item.getEntityCode(), 80),
                item.getTimezone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualNexusWindowView> toManualNexusWindowViews(List<ManualNexusWindow> items) {
        List<ManualNexusWindowView> views = new ArrayList<>();
        for (ManualNexusWindow item : items) {
            views.add(toManualNexusWindowView(item));
        }
        return views;
    }

    public static double sumManualNexusWindowView(ManualNexusWindowView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return (double) parsedGraceDays + (double) parsedBatchSize;
    }
}
