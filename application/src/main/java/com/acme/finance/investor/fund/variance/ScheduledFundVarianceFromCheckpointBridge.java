package com.acme.finance.investor.fund.variance;

import com.acme.finance.investor.distribution.target.DistributionCheckpoint;
import com.acme.finance.investor.distribution.target.DistributionCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledFundVarianceFromCheckpointBridge {
    private ScheduledFundVarianceFromCheckpointBridge() {}

    public static Map<String, Double> summarizeDistributionCheckpointsForVariance(List<DistributionCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DistributionCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledFundVariance> deriveScheduledFundVariancesFromCheckpoint(List<DistributionCheckpoint> items) {
        List<ScheduledFundVariance> out = new ArrayList<>();
        for (DistributionCheckpoint item : items) {
            ScheduledFundVariance derived = ScheduledFundVariances.newScheduledFundVariance(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyScheduledFundVarianceExtra(ScheduledFundVariance item) {
        return DistributionCheckpointPolicies.normalizeDistributionCheckpointCode(item.getCode());
    }
}
