package com.acme.finance.fpna.allocation.slot;

import com.acme.finance.fpna.allocation.policy.StrictAllocationNotice;
import com.acme.finance.fpna.allocation.policy.StrictAllocationNoticePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationProposalFromNoticeBridge {
    private AllocationProposalFromNoticeBridge() {}

    public static Map<String, Double> summarizeStrictAllocationNoticesForProposal(List<StrictAllocationNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictAllocationNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationProposal> deriveAllocationProposalsFromNotice(List<StrictAllocationNotice> items) {
        List<AllocationProposal> out = new ArrayList<>();
        for (StrictAllocationNotice item : items) {
            AllocationProposal derived = AllocationProposals.newAllocationProposal(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileAllocationProposal(AllocationProposal item) {
        return StrictAllocationNoticePolicies.normalizeStrictAllocationNoticeCode(item.getCode());
    }
}
