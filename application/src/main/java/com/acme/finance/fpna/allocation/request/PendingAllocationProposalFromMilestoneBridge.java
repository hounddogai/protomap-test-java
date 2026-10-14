package com.acme.finance.fpna.allocation.request;

import com.acme.finance.fpna.driver.snapshot.GlobalDriverMilestone;
import com.acme.finance.fpna.driver.snapshot.PendingDriverManifestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingAllocationProposalFromMilestoneBridge {
    private PendingAllocationProposalFromMilestoneBridge() {}

    public static Map<String, Double> summarizeGlobalDriverMilestonesForProposal(List<GlobalDriverMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalDriverMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<PendingAllocationProposal> derivePendingAllocationProposalsFromMilestone(List<GlobalDriverMilestone> items) {
        List<PendingAllocationProposal> out = new ArrayList<>();
        for (GlobalDriverMilestone item : items) {
            PendingAllocationProposal derived = PendingAllocationProposals.newPendingAllocationProposal(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String planPendingAllocationProposal(PendingAllocationProposal item) {
        return PendingDriverManifestPolicies.pendingDriverManifestBucket(item.measuredValue());
    }
}
