package com.acme.finance.investor.allocation.assignment;

import com.acme.finance.investor.nav.proposal.LegacyNavProposal;
import com.acme.finance.investor.nav.proposal.NavRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationBundleFromProposalBridge {
    private AllocationBundleFromProposalBridge() {}

    public static Map<String, Double> summarizeLegacyNavProposalsForBundle(List<LegacyNavProposal> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyNavProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationBundle> deriveAllocationBundlesFromProposal(List<LegacyNavProposal> items) {
        List<AllocationBundle> out = new ArrayList<>();
        for (LegacyNavProposal item : items) {
            AllocationBundle derived = AllocationBundles.newAllocationBundle(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double normalizeAllocationBundle(AllocationBundle item) {
        return NavRecordPolicies.navRecordWeight(1, true);
    }
}
