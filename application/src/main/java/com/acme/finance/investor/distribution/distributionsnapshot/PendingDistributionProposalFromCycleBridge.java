package com.acme.finance.investor.distribution.distributionsnapshot;

import com.acme.finance.investor.allocation.cycle.AllocationBatchPolicies;
import com.acme.finance.investor.allocation.cycle.ScheduledAllocationCycle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingDistributionProposalFromCycleBridge {
    private PendingDistributionProposalFromCycleBridge() {}

    public static Map<String, Double> summarizeScheduledAllocationCyclesForProposal(List<ScheduledAllocationCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledAllocationCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<PendingDistributionProposal> derivePendingDistributionProposalsFromCycle(List<ScheduledAllocationCycle> items) {
        List<PendingDistributionProposal> out = new ArrayList<>();
        for (ScheduledAllocationCycle item : items) {
            PendingDistributionProposal derived = PendingDistributionProposals.newPendingDistributionProposal(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computePendingDistributionProposal(PendingDistributionProposal item) {
        return AllocationBatchPolicies.classifyAllocationBatch(item.weightedTotal());
    }
}
