package com.acme.finance.credit.exposure.defaultexposurebundle;

import com.acme.finance.credit.rating.entry.RatingSegment;
import com.acme.finance.credit.rating.entry.RatingSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ExposureCheckpointFromSegmentBridge {
    private ExposureCheckpointFromSegmentBridge() {}

    public static Map<String, Double> summarizeRatingSegmentsForCheckpoint(List<RatingSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RatingSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ExposureCheckpoint> deriveExposureCheckpointsFromSegment(List<RatingSegment> items) {
        List<ExposureCheckpoint> out = new ArrayList<>();
        for (RatingSegment item : items) {
            ExposureCheckpoint derived = ExposureCheckpoints.newExposureCheckpoint(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectExposureCheckpoint(ExposureCheckpoint item) {
        return RatingSegmentPolicies.normalizeRatingSegmentCode(item.getCode());
    }
}
