package com.acme.finance.fpna.variance.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VarianceSnapshotViews {
    private VarianceSnapshotViews() {}

    public static VarianceSnapshotView toVarianceSnapshotView(VarianceSnapshot item) {
        return new VarianceSnapshotView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 40),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getDurationMinutes()),
                Text.truncate(item.getDescription(), 64),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getChannel(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VarianceSnapshotView> toVarianceSnapshotViews(List<VarianceSnapshot> items) {
        List<VarianceSnapshotView> views = new ArrayList<>();
        for (VarianceSnapshot item : items) {
            views.add(toVarianceSnapshotView(item));
        }
        return views;
    }

    public static double sumVarianceSnapshotView(VarianceSnapshotView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return (double) parsedQuantity + (double) parsedDurationMinutes + (double) parsedStartsAt;
    }
}
