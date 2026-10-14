package com.acme.finance.investor.allocation.allocationvariance;

import com.acme.finance.investor.distribution.proposal.DistributionMilestonePolicies;
import com.acme.finance.investor.distribution.proposal.PrimaryDistributionProposal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictAllocationCycleFromProposalBridge {
    private StrictAllocationCycleFromProposalBridge() {}

    public static Map<String, Double> summarizePrimaryDistributionProposalsForCycle(List<PrimaryDistributionProposal> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryDistributionProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<StrictAllocationCycle> deriveStrictAllocationCyclesFromProposal(List<PrimaryDistributionProposal> items) {
        List<StrictAllocationCycle> out = new ArrayList<>();
        for (PrimaryDistributionProposal item : items) {
            StrictAllocationCycle derived = StrictAllocationCycles.newStrictAllocationCycle(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignStrictAllocationCycle(StrictAllocationCycle item) {
        return DistributionMilestonePolicies.classifyDistributionMilestone(item.projectedExposure());
    }
}
