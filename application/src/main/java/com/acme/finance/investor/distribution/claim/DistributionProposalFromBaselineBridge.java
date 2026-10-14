package com.acme.finance.investor.distribution.claim;

import com.acme.finance.investor.nav.tier.NavBaseline;
import com.acme.finance.investor.nav.tier.NavTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DistributionProposalFromBaselineBridge {
    private DistributionProposalFromBaselineBridge() {}

    public static Map<String, Double> summarizeNavBaselinesForProposal(List<NavBaseline> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NavBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<DistributionProposal> deriveDistributionProposalsFromBaseline(List<NavBaseline> items) {
        List<DistributionProposal> out = new ArrayList<>();
        for (NavBaseline item : items) {
            DistributionProposal derived = DistributionProposals.newDistributionProposal(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeDistributionProposal(DistributionProposal item) {
        return NavTierPolicies.normalizeNavTierCode(item.getCode());
    }
}
