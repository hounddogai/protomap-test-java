package com.acme.finance.credit.rating.snapshot;

import com.acme.finance.credit.exposure.claim.ExposureQuota;
import com.acme.finance.credit.exposure.claim.ExposureQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RatingSnapshotFromQuotaBridge {
    private RatingSnapshotFromQuotaBridge() {}

    public static Map<String, Double> summarizeExposureQuotasForSnapshot(List<ExposureQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ExposureQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RatingSnapshot> deriveRatingSnapshotsFromQuota(List<ExposureQuota> items) {
        List<RatingSnapshot> out = new ArrayList<>();
        for (ExposureQuota item : items) {
            RatingSnapshot derived = RatingSnapshots.newRatingSnapshot(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleRatingSnapshot(RatingSnapshot item) {
        return ExposureQuotaPolicies.normalizeExposureQuotaCode(item.getCode());
    }
}
