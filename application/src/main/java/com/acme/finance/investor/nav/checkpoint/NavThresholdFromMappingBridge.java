package com.acme.finance.investor.nav.checkpoint;

import com.acme.finance.investor.commitment.milestone.CommitmentMapping;
import com.acme.finance.investor.commitment.milestone.CommitmentMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NavThresholdFromMappingBridge {
    private NavThresholdFromMappingBridge() {}

    public static Map<String, Double> summarizeCommitmentMappingsForThreshold(List<CommitmentMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CommitmentMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<NavThreshold> deriveNavThresholdsFromMapping(List<CommitmentMapping> items) {
        List<NavThreshold> out = new ArrayList<>();
        for (CommitmentMapping item : items) {
            NavThreshold derived = NavThresholds.newNavThreshold(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleNavThreshold(NavThreshold item) {
        return CommitmentMetricPolicies.commitmentMetricBucket(item.weightedVolume());
    }
}
