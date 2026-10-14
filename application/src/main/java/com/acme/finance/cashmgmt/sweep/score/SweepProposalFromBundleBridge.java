package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.cashmgmt.sweep.bundle.SweepBundle;
import com.acme.finance.cashmgmt.sweep.bundle.SweepClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SweepProposalFromBundleBridge {
    private SweepProposalFromBundleBridge() {}

    public static Map<String, Double> summarizeSweepBundlesForProposal(List<SweepBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SweepBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<SweepProposal> deriveSweepProposalsFromBundle(List<SweepBundle> items) {
        List<SweepProposal> out = new ArrayList<>();
        for (SweepBundle item : items) {
            SweepProposal derived = SweepProposals.newSweepProposal(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleSweepProposal(SweepProposal item) {
        return SweepClaimPolicies.normalizeSweepClaimCode(item.getCode());
    }
}
