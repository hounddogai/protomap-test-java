package com.acme.finance.investor.allocation.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyAllocationSnapshotViews {
    private LegacyAllocationSnapshotViews() {}

    public static LegacyAllocationSnapshotView toLegacyAllocationSnapshotView(LegacyAllocationSnapshot item) {
        return new LegacyAllocationSnapshotView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                Text.truncate(item.getSummary(), 80),
                item.getChannel(),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyAllocationSnapshotView> toLegacyAllocationSnapshotViews(List<LegacyAllocationSnapshot> items) {
        List<LegacyAllocationSnapshotView> views = new ArrayList<>();
        for (LegacyAllocationSnapshot item : items) {
            views.add(toLegacyAllocationSnapshotView(item));
        }
        return views;
    }

    public static double sumLegacyAllocationSnapshotView(LegacyAllocationSnapshotView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedLimit = Integer.parseInt(view.limit());
        return (double) parsedWindowDays + (double) parsedCreatedAt + (double) parsedLimit;
    }
}
