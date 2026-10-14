package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.fpna.planversion.slot.BatchedPlanVersionSlotPolicies;
import com.acme.finance.fpna.planversion.slot.BatchedPlanVersionThreshold;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalHeadcountPlanGroupFromThresholdBridge {
    private RegionalHeadcountPlanGroupFromThresholdBridge() {}

    public static Map<String, Double> summarizeBatchedPlanVersionThresholdsForGroup(List<BatchedPlanVersionThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedPlanVersionThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalHeadcountPlanGroup> deriveRegionalHeadcountPlanGroupsFromThreshold(List<BatchedPlanVersionThreshold> items) {
        List<RegionalHeadcountPlanGroup> out = new ArrayList<>();
        for (BatchedPlanVersionThreshold item : items) {
            RegionalHeadcountPlanGroup derived = RegionalHeadcountPlanGroups.newRegionalHeadcountPlanGroup(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double computeRegionalHeadcountPlanGroup(RegionalHeadcountPlanGroup item) {
        return BatchedPlanVersionSlotPolicies.batchedPlanVersionSlotWeight(7, true);
    }
}
