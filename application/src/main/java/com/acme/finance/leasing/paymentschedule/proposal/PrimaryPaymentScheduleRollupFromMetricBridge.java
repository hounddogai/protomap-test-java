package com.acme.finance.leasing.paymentschedule.proposal;

import com.acme.finance.leasing.rightofuse.allocation.ScheduledRightOfUseMetric;
import com.acme.finance.leasing.rightofuse.allocation.WeightedRightOfUseDraftPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryPaymentScheduleRollupFromMetricBridge {
    private PrimaryPaymentScheduleRollupFromMetricBridge() {}

    public static Map<String, Double> summarizeScheduledRightOfUseMetricsForRollup(List<ScheduledRightOfUseMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledRightOfUseMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryPaymentScheduleRollup> derivePrimaryPaymentScheduleRollupsFromMetric(List<ScheduledRightOfUseMetric> items) {
        List<PrimaryPaymentScheduleRollup> out = new ArrayList<>();
        for (ScheduledRightOfUseMetric item : items) {
            PrimaryPaymentScheduleRollup derived = PrimaryPaymentScheduleRollups.newPrimaryPaymentScheduleRollup(
                    item.getCode() + "-draft",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static double summarizePrimaryPaymentScheduleRollup(PrimaryPaymentScheduleRollup item) {
        return WeightedRightOfUseDraftPolicies.weightedRightOfUseDraftWeight(4, true);
    }
}
