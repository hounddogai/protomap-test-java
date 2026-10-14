package com.acme.finance.taxops.nexus.schedule;

import com.acme.finance.taxops.withholding.withholdingreview.TieredWithholdingReview;
import com.acme.finance.taxops.withholding.withholdingreview.TieredWithholdingReviewPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackNexusSegmentFromReviewBridge {
    private FallbackNexusSegmentFromReviewBridge() {}

    public static Map<String, Double> summarizeTieredWithholdingReviewsForSegment(List<TieredWithholdingReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredWithholdingReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackNexusSegment> deriveFallbackNexusSegmentsFromReview(List<TieredWithholdingReview> items) {
        List<FallbackNexusSegment> out = new ArrayList<>();
        for (TieredWithholdingReview item : items) {
            FallbackNexusSegment derived = FallbackNexusSegments.newFallbackNexusSegment(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyFallbackNexusSegment(FallbackNexusSegment item) {
        return TieredWithholdingReviewPolicies.tieredWithholdingReviewBucket(item.weightedVolume());
    }
}
