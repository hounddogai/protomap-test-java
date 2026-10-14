package com.acme.finance.revrec.performanceobligation.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationSnapshotViews {
    private PerformanceObligationSnapshotViews() {}

    public static PerformanceObligationSnapshotView toPerformanceObligationSnapshotView(PerformanceObligationSnapshot item) {
        return new PerformanceObligationSnapshotView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Text.truncate(item.getEntityCode(), 120),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PerformanceObligationSnapshotView> toPerformanceObligationSnapshotViews(List<PerformanceObligationSnapshot> items) {
        List<PerformanceObligationSnapshotView> views = new ArrayList<>();
        for (PerformanceObligationSnapshot item : items) {
            views.add(toPerformanceObligationSnapshotView(item));
        }
        return views;
    }

    public static double sumPerformanceObligationSnapshotView(PerformanceObligationSnapshotView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        int parsedLimit = Integer.parseInt(view.limit());
        return parsedFloorValue + (double) parsedUpdatedAt + (double) parsedLimit;
    }
}
