package com.acme.finance.fpna.variance.variancethreshold;

import com.acme.finance.fpna.planversion.slot.ScheduledPlanVersionRollup;
import com.acme.finance.fpna.planversion.slot.ScheduledPlanVersionRollupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledVarianceThresholdFromRollupBridge {
    private ScheduledVarianceThresholdFromRollupBridge() {}

    public static Map<String, Double> summarizeScheduledPlanVersionRollupsForThreshold(List<ScheduledPlanVersionRollup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledPlanVersionRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledVarianceThreshold> deriveScheduledVarianceThresholdsFromRollup(List<ScheduledPlanVersionRollup> items) {
        List<ScheduledVarianceThreshold> out = new ArrayList<>();
        for (ScheduledPlanVersionRollup item : items) {
            ScheduledVarianceThreshold derived = ScheduledVarianceThresholds.newScheduledVarianceThreshold(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeScheduledVarianceThreshold(ScheduledVarianceThreshold item) {
        return ScheduledPlanVersionRollupPolicies.classifyScheduledPlanVersionRollup(item.measuredValue());
    }
}
