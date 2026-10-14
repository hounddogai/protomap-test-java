package com.acme.finance.credit.covenant.tier;

import com.acme.finance.credit.rating.metric.LegacyRatingProposal;
import com.acme.finance.credit.rating.metric.LegacyRatingProposalPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredCovenantMilestoneFromProposalBridge {
    private TieredCovenantMilestoneFromProposalBridge() {}

    public static Map<String, Double> summarizeLegacyRatingProposalsForMilestone(List<LegacyRatingProposal> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyRatingProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<TieredCovenantMilestone> deriveTieredCovenantMilestonesFromProposal(List<LegacyRatingProposal> items) {
        List<TieredCovenantMilestone> out = new ArrayList<>();
        for (LegacyRatingProposal item : items) {
            TieredCovenantMilestone derived = TieredCovenantMilestones.newTieredCovenantMilestone(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectTieredCovenantMilestone(TieredCovenantMilestone item) {
        return LegacyRatingProposalPolicies.legacyRatingProposalBucket(item.measuredValue());
    }
}
