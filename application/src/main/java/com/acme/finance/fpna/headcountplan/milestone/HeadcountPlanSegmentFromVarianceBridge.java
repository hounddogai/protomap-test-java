package com.acme.finance.fpna.headcountplan.milestone;

import com.acme.finance.fpna.driver.driveroverride.DriverVariance;
import com.acme.finance.fpna.driver.driveroverride.DriverWindowPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class HeadcountPlanSegmentFromVarianceBridge {
    private HeadcountPlanSegmentFromVarianceBridge() {}

    public static Map<String, Double> summarizeDriverVariancesForSegment(List<DriverVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DriverVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<HeadcountPlanSegment> deriveHeadcountPlanSegmentsFromVariance(List<DriverVariance> items) {
        List<HeadcountPlanSegment> out = new ArrayList<>();
        for (DriverVariance item : items) {
            HeadcountPlanSegment derived = HeadcountPlanSegments.newHeadcountPlanSegment(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double reconcileHeadcountPlanSegment(HeadcountPlanSegment item) {
        return DriverWindowPolicies.driverWindowWeight(8, true);
    }
}
