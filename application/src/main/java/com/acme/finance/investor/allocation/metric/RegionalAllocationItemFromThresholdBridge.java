package com.acme.finance.investor.allocation.metric;

import com.acme.finance.investor.commitment.commitmenttarget.BatchedCommitmentTargetPolicies;
import com.acme.finance.investor.commitment.commitmenttarget.SeasonalCommitmentThreshold;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalAllocationItemFromThresholdBridge {
    private RegionalAllocationItemFromThresholdBridge() {}

    public static Map<String, Double> summarizeSeasonalCommitmentThresholdsForItem(List<SeasonalCommitmentThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalCommitmentThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalAllocationItem> deriveRegionalAllocationItemsFromThreshold(List<SeasonalCommitmentThreshold> items) {
        List<RegionalAllocationItem> out = new ArrayList<>();
        for (SeasonalCommitmentThreshold item : items) {
            RegionalAllocationItem derived = RegionalAllocationItems.newRegionalAllocationItem(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankRegionalAllocationItem(RegionalAllocationItem item) {
        return BatchedCommitmentTargetPolicies.normalizeBatchedCommitmentTargetCode(item.getCode());
    }
}
