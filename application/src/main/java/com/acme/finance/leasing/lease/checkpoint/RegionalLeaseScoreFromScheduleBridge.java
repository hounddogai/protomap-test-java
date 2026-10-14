package com.acme.finance.leasing.lease.checkpoint;

import com.acme.finance.leasing.renewal.renewalschedule.BatchedRenewalGroupPolicies;
import com.acme.finance.leasing.renewal.renewalschedule.ManualRenewalSchedule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalLeaseScoreFromScheduleBridge {
    private RegionalLeaseScoreFromScheduleBridge() {}

    public static Map<String, Double> summarizeManualRenewalSchedulesForScore(List<ManualRenewalSchedule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualRenewalSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalLeaseScore> deriveRegionalLeaseScoresFromSchedule(List<ManualRenewalSchedule> items) {
        List<RegionalLeaseScore> out = new ArrayList<>();
        for (ManualRenewalSchedule item : items) {
            RegionalLeaseScore derived = RegionalLeaseScores.newRegionalLeaseScore(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileRegionalLeaseScore(RegionalLeaseScore item) {
        return BatchedRenewalGroupPolicies.classifyBatchedRenewalGroup(item.weightedTotal());
    }
}
