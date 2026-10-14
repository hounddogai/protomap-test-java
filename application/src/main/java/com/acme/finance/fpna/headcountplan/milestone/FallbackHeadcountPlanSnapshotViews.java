package com.acme.finance.fpna.headcountplan.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackHeadcountPlanSnapshotViews {
    private FallbackHeadcountPlanSnapshotViews() {}

    public static FallbackHeadcountPlanSnapshotView toFallbackHeadcountPlanSnapshotView(FallbackHeadcountPlanSnapshot item) {
        return new FallbackHeadcountPlanSnapshotView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Text.truncate(item.getEntityCode(), 80),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackHeadcountPlanSnapshotView> toFallbackHeadcountPlanSnapshotViews(List<FallbackHeadcountPlanSnapshot> items) {
        List<FallbackHeadcountPlanSnapshotView> views = new ArrayList<>();
        for (FallbackHeadcountPlanSnapshot item : items) {
            views.add(toFallbackHeadcountPlanSnapshotView(item));
        }
        return views;
    }

    public static double sumFallbackHeadcountPlanSnapshotView(FallbackHeadcountPlanSnapshotView view) {
        int parsedRetries = Integer.parseInt(view.retriesText());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return (double) parsedRetries + parsedRatio + (double) parsedUpdatedAt;
    }
}
