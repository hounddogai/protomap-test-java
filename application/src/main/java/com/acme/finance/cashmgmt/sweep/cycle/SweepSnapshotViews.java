package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SweepSnapshotViews {
    private SweepSnapshotViews() {}

    public static SweepSnapshotView toSweepSnapshotView(SweepSnapshot item) {
        return new SweepSnapshotView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Text.truncate(item.getChecksum(), 80),
                Integer.toString(item.getVersion()),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SweepSnapshotView> toSweepSnapshotViews(List<SweepSnapshot> items) {
        List<SweepSnapshotView> views = new ArrayList<>();
        for (SweepSnapshot item : items) {
            views.add(toSweepSnapshotView(item));
        }
        return views;
    }

    public static double sumSweepSnapshotView(SweepSnapshotView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedVersion = Integer.parseInt(view.versionText());
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        return parsedPrincipal + (double) parsedVersion + parsedFxRate;
    }
}
