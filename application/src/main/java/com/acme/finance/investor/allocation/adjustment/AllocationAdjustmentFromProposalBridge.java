package com.acme.finance.investor.allocation.adjustment;

import com.acme.finance.investor.nav.claim.TieredNavProposal;
import com.acme.finance.investor.nav.claim.TieredNavProposalPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationAdjustmentFromProposalBridge {
    private AllocationAdjustmentFromProposalBridge() {}

    public static Map<String, Double> summarizeTieredNavProposalsForAdjustment(List<TieredNavProposal> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredNavProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationAdjustment> deriveAllocationAdjustmentsFromProposal(List<TieredNavProposal> items) {
        List<AllocationAdjustment> out = new ArrayList<>();
        for (TieredNavProposal item : items) {
            AllocationAdjustment derived = AllocationAdjustments.newAllocationAdjustment(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeAllocationAdjustment(AllocationAdjustment item) {
        return TieredNavProposalPolicies.tieredNavProposalBucket(item.adjustedValue());
    }
}
