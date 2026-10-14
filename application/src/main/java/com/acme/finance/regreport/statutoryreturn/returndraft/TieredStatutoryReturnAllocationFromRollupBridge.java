package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.regreport.submission.tier.PendingSubmissionTierPolicies;
import com.acme.finance.regreport.submission.tier.SubmissionRollup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredStatutoryReturnAllocationFromRollupBridge {
    private TieredStatutoryReturnAllocationFromRollupBridge() {}

    public static Map<String, Double> summarizeSubmissionRollupsForAllocation(List<SubmissionRollup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SubmissionRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<TieredStatutoryReturnAllocation> deriveTieredStatutoryReturnAllocationsFromRollup(List<SubmissionRollup> items) {
        List<TieredStatutoryReturnAllocation> out = new ArrayList<>();
        for (SubmissionRollup item : items) {
            TieredStatutoryReturnAllocation derived = TieredStatutoryReturnAllocations.newTieredStatutoryReturnAllocation(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyTieredStatutoryReturnAllocation(TieredStatutoryReturnAllocation item) {
        return PendingSubmissionTierPolicies.normalizePendingSubmissionTierCode(item.getCode());
    }
}
