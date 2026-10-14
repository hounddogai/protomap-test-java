package com.acme.finance.revrec.deferral.tier;

import com.acme.finance.revrec.schedule.claim.DefaultScheduleVariance;
import com.acme.finance.revrec.schedule.claim.ScheduledScheduleAssignmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DeferralThresholdFromVarianceBridge {
    private DeferralThresholdFromVarianceBridge() {}

    public static Map<String, Double> summarizeDefaultScheduleVariancesForThreshold(List<DefaultScheduleVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultScheduleVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<DeferralThreshold> deriveDeferralThresholdsFromVariance(List<DefaultScheduleVariance> items) {
        List<DeferralThreshold> out = new ArrayList<>();
        for (DefaultScheduleVariance item : items) {
            DeferralThreshold derived = DeferralThresholds.newDeferralThreshold(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeDeferralThreshold(DeferralThreshold item) {
        return ScheduledScheduleAssignmentPolicies.classifyScheduledScheduleAssignment(item.measuredValue());
    }
}
