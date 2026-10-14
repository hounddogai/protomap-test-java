package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.closeops.accrual.accrualassignment.RegionalAccrualClaim;
import com.acme.finance.closeops.accrual.accrualassignment.RegionalAccrualClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class EliminationMilestoneFromClaimBridge {
    private EliminationMilestoneFromClaimBridge() {}

    public static Map<String, Double> summarizeRegionalAccrualClaimsForMilestone(List<RegionalAccrualClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalAccrualClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<EliminationMilestone> deriveEliminationMilestonesFromClaim(List<RegionalAccrualClaim> items) {
        List<EliminationMilestone> out = new ArrayList<>();
        for (RegionalAccrualClaim item : items) {
            EliminationMilestone derived = EliminationMilestones.newEliminationMilestone(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyEliminationMilestoneExtra(EliminationMilestone item) {
        return RegionalAccrualClaimPolicies.regionalAccrualClaimBucket(item.weightedVolume());
    }
}
