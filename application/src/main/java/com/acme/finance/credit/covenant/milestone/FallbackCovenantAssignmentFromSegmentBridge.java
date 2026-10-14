package com.acme.finance.credit.covenant.milestone;

import com.acme.finance.credit.exposure.exposuresegment.ExposureAssignmentPolicies;
import com.acme.finance.credit.exposure.exposuresegment.RollingExposureSegment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackCovenantAssignmentFromSegmentBridge {
    private FallbackCovenantAssignmentFromSegmentBridge() {}

    public static Map<String, Double> summarizeRollingExposureSegmentsForAssignment(List<RollingExposureSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingExposureSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackCovenantAssignment> deriveFallbackCovenantAssignmentsFromSegment(List<RollingExposureSegment> items) {
        List<FallbackCovenantAssignment> out = new ArrayList<>();
        for (RollingExposureSegment item : items) {
            FallbackCovenantAssignment derived = FallbackCovenantAssignments.newFallbackCovenantAssignment(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String deriveFallbackCovenantAssignment(FallbackCovenantAssignment item) {
        return ExposureAssignmentPolicies.exposureAssignmentBucket(item.projectedLoad());
    }
}
