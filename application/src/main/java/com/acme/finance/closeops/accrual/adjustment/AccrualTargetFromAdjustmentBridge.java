package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.closeops.accrual.notice.AccrualAdjustment;
import com.acme.finance.closeops.accrual.notice.AccrualMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AccrualTargetFromAdjustmentBridge {
    private AccrualTargetFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeAccrualAdjustmentsForTarget(List<AccrualAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AccrualAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<AccrualTarget> deriveAccrualTargetsFromAdjustment(List<AccrualAdjustment> items) {
        List<AccrualTarget> out = new ArrayList<>();
        for (AccrualAdjustment item : items) {
            AccrualTarget derived = AccrualTargets.newAccrualTarget(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreAccrualTarget(AccrualTarget item) {
        return AccrualMilestonePolicies.classifyAccrualMilestone(item.netTotal());
    }
}
