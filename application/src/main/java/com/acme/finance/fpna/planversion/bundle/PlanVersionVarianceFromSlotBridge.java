package com.acme.finance.fpna.planversion.bundle;

import com.acme.finance.fpna.headcountplan.recorditem.HeadcountPlanSlot;
import com.acme.finance.fpna.headcountplan.recorditem.HeadcountPlanSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PlanVersionVarianceFromSlotBridge {
    private PlanVersionVarianceFromSlotBridge() {}

    public static Map<String, Double> summarizeHeadcountPlanSlotsForVariance(List<HeadcountPlanSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (HeadcountPlanSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<PlanVersionVariance> derivePlanVersionVariancesFromSlot(List<HeadcountPlanSlot> items) {
        List<PlanVersionVariance> out = new ArrayList<>();
        for (HeadcountPlanSlot item : items) {
            PlanVersionVariance derived = PlanVersionVariances.newPlanVersionVariance(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocatePlanVersionVariance(PlanVersionVariance item) {
        return HeadcountPlanSlotPolicies.classifyHeadcountPlanSlot(item.weightedLoad());
    }
}
