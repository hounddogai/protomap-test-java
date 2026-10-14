package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.investor.nav.proposal.BatchedNavProposal;
import com.acme.finance.investor.nav.proposal.NavRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CapitalCallThresholdFromProposalBridge {
    private CapitalCallThresholdFromProposalBridge() {}

    public static Map<String, Double> summarizeBatchedNavProposalsForThreshold(List<BatchedNavProposal> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedNavProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CapitalCallThreshold> deriveCapitalCallThresholdsFromProposal(List<BatchedNavProposal> items) {
        List<CapitalCallThreshold> out = new ArrayList<>();
        for (BatchedNavProposal item : items) {
            CapitalCallThreshold derived = CapitalCallThresholds.newCapitalCallThreshold(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double balanceCapitalCallThreshold(CapitalCallThreshold item) {
        return NavRecordPolicies.navRecordWeight(1, true);
    }
}
