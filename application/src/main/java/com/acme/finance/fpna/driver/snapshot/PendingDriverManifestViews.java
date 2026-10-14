package com.acme.finance.fpna.driver.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingDriverManifestViews {
    private PendingDriverManifestViews() {}

    public static PendingDriverManifestView toPendingDriverManifestView(PendingDriverManifest item) {
        return new PendingDriverManifestView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                Integer.toString(item.getCreatedAt()),
                item.getOwnerId(),
                item.getSource(),
                item.getGlAccount(),
                Text.truncate(item.getSegment(), 80),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Text.truncate(item.getDescription(), 64),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingDriverManifestView> toPendingDriverManifestViews(List<PendingDriverManifest> items) {
        List<PendingDriverManifestView> views = new ArrayList<>();
        for (PendingDriverManifest item : items) {
            views.add(toPendingDriverManifestView(item));
        }
        return views;
    }

    public static double sumPendingDriverManifestView(PendingDriverManifestView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return (double) parsedCreatedAt + parsedThreshold + parsedMinimum;
    }
}
