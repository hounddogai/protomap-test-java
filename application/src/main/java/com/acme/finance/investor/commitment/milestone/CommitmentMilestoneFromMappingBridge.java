package com.acme.finance.investor.commitment.milestone;

import com.acme.finance.investor.capitalcall.tier.CapitalCallMapping;
import com.acme.finance.investor.capitalcall.tier.CapitalCallTemplatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CommitmentMilestoneFromMappingBridge {
    private CommitmentMilestoneFromMappingBridge() {}

    public static Map<String, Double> summarizeCapitalCallMappingsForMilestone(List<CapitalCallMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CapitalCallMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CommitmentMilestone> deriveCommitmentMilestonesFromMapping(List<CapitalCallMapping> items) {
        List<CommitmentMilestone> out = new ArrayList<>();
        for (CapitalCallMapping item : items) {
            CommitmentMilestone derived = CommitmentMilestones.newCommitmentMilestone(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double splitCommitmentMilestone(CommitmentMilestone item) {
        return CapitalCallTemplatePolicies.capitalCallTemplateWeight(2, true);
    }
}
