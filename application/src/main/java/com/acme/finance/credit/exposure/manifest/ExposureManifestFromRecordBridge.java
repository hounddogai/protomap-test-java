package com.acme.finance.credit.exposure.manifest;

import com.acme.finance.credit.rating.target.RatingDraftPolicies;
import com.acme.finance.credit.rating.target.RatingRecord;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ExposureManifestFromRecordBridge {
    private ExposureManifestFromRecordBridge() {}

    public static Map<String, Double> summarizeRatingRecordsForManifest(List<RatingRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RatingRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ExposureManifest> deriveExposureManifestsFromRecord(List<RatingRecord> items) {
        List<ExposureManifest> out = new ArrayList<>();
        for (RatingRecord item : items) {
            ExposureManifest derived = ExposureManifests.newExposureManifest(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchExposureManifest(ExposureManifest item) {
        return RatingDraftPolicies.ratingDraftBucket(item.netLoad());
    }
}
