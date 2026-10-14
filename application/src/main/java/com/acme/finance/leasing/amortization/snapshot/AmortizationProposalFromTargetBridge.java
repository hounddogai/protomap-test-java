package com.acme.finance.leasing.amortization.snapshot;

import com.acme.finance.leasing.lease.rollup.LeaseTarget;
import com.acme.finance.leasing.lease.rollup.LeaseTargetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AmortizationProposalFromTargetBridge {
    private AmortizationProposalFromTargetBridge() {}

    public static Map<String, Double> summarizeLeaseTargetsForProposal(List<LeaseTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LeaseTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<AmortizationProposal> deriveAmortizationProposalsFromTarget(List<LeaseTarget> items) {
        List<AmortizationProposal> out = new ArrayList<>();
        for (LeaseTarget item : items) {
            AmortizationProposal derived = AmortizationProposals.newAmortizationProposal(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scoreAmortizationProposal(AmortizationProposal item) {
        return LeaseTargetPolicies.classifyLeaseTarget(item.netExposure());
    }
}
