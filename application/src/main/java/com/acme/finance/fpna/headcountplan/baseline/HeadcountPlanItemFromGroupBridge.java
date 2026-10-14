package com.acme.finance.fpna.headcountplan.baseline;

import com.acme.finance.fpna.variance.variancegroup.PrimaryVarianceGroup;
import com.acme.finance.fpna.variance.variancegroup.PrimaryVarianceGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class HeadcountPlanItemFromGroupBridge {
    private HeadcountPlanItemFromGroupBridge() {}

    public static Map<String, Double> summarizePrimaryVarianceGroupsForItem(List<PrimaryVarianceGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryVarianceGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<HeadcountPlanItem> deriveHeadcountPlanItemsFromGroup(List<PrimaryVarianceGroup> items) {
        List<HeadcountPlanItem> out = new ArrayList<>();
        for (PrimaryVarianceGroup item : items) {
            HeadcountPlanItem derived = HeadcountPlanItems.newHeadcountPlanItem(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateHeadcountPlanItem(HeadcountPlanItem item) {
        return PrimaryVarianceGroupPolicies.classifyPrimaryVarianceGroup(item.projectedTotal());
    }
}
