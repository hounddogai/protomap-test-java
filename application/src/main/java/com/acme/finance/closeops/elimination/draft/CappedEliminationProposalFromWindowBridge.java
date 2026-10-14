package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.closeops.periodclose.closewindow.AdaptivePeriodCloseWindow;
import com.acme.finance.closeops.periodclose.closewindow.StrictPeriodCloseBatchPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedEliminationProposalFromWindowBridge {
    private CappedEliminationProposalFromWindowBridge() {}

    public static Map<String, Double> summarizeAdaptivePeriodCloseWindowsForProposal(List<AdaptivePeriodCloseWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptivePeriodCloseWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CappedEliminationProposal> deriveCappedEliminationProposalsFromWindow(List<AdaptivePeriodCloseWindow> items) {
        List<CappedEliminationProposal> out = new ArrayList<>();
        for (AdaptivePeriodCloseWindow item : items) {
            CappedEliminationProposal derived = CappedEliminationProposals.newCappedEliminationProposal(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreCappedEliminationProposal(CappedEliminationProposal item) {
        return StrictPeriodCloseBatchPolicies.strictPeriodCloseBatchBucket(item.netValue());
    }
}
