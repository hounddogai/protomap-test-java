package com.acme.finance.credit.rating.quota;

import com.acme.finance.credit.exposure.snapshot.ExposureSnapshot;
import com.acme.finance.credit.exposure.snapshot.ExposureSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RatingBaselineFromSnapshotBridge {
    private RatingBaselineFromSnapshotBridge() {}

    public static Map<String, Double> summarizeExposureSnapshotsForBaseline(List<ExposureSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ExposureSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RatingBaseline> deriveRatingBaselinesFromSnapshot(List<ExposureSnapshot> items) {
        List<RatingBaseline> out = new ArrayList<>();
        for (ExposureSnapshot item : items) {
            RatingBaseline derived = RatingBaselines.newRatingBaseline(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileRatingBaseline(RatingBaseline item) {
        return ExposureSnapshotPolicies.normalizeExposureSnapshotCode(item.getCode());
    }
}
