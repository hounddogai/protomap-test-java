package com.acme.finance.fpna.planversion.versionthreshold;

import com.acme.finance.fpna.headcountplan.adjustment.HeadcountPlanAdjustment;
import com.acme.finance.fpna.headcountplan.adjustment.HeadcountPlanAdjustmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PlanVersionScheduleFromAdjustmentBridge {
    private PlanVersionScheduleFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeHeadcountPlanAdjustmentsForSchedule(List<HeadcountPlanAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (HeadcountPlanAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PlanVersionSchedule> derivePlanVersionSchedulesFromAdjustment(List<HeadcountPlanAdjustment> items) {
        List<PlanVersionSchedule> out = new ArrayList<>();
        for (HeadcountPlanAdjustment item : items) {
            PlanVersionSchedule derived = PlanVersionSchedules.newPlanVersionSchedule(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double estimatePlanVersionSchedule(PlanVersionSchedule item) {
        return HeadcountPlanAdjustmentPolicies.headcountPlanAdjustmentWeight(3, true);
    }
}
