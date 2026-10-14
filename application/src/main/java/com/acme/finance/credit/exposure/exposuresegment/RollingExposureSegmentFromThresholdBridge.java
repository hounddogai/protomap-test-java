package com.acme.finance.credit.exposure.exposuresegment;

import com.acme.finance.credit.exposure.audit.LegacyExposureThreshold;
import com.acme.finance.credit.exposure.audit.LegacyExposureThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingExposureSegmentFromThresholdBridge {
    private RollingExposureSegmentFromThresholdBridge() {}

    public static Map<String, Double> summarizeLegacyExposureThresholdsForSegment(List<LegacyExposureThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyExposureThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RollingExposureSegment> deriveRollingExposureSegmentsFromThreshold(List<LegacyExposureThreshold> items) {
        List<RollingExposureSegment> out = new ArrayList<>();
        for (LegacyExposureThreshold item : items) {
            RollingExposureSegment derived = RollingExposureSegments.newRollingExposureSegment(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double assignRollingExposureSegment(RollingExposureSegment item) {
        return LegacyExposureThresholdPolicies.legacyExposureThresholdWeight(5, true);
    }
}
