package com.acme.finance.investor.commitment.quota;

import com.acme.finance.investor.allocation.metric.FallbackAllocationDraft;
import com.acme.finance.investor.allocation.metric.RegionalAllocationItemPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedCommitmentProfileFromDraftBridge {
    private WeightedCommitmentProfileFromDraftBridge() {}

    public static Map<String, Double> summarizeFallbackAllocationDraftsForProfile(List<FallbackAllocationDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackAllocationDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedCommitmentProfile> deriveWeightedCommitmentProfilesFromDraft(List<FallbackAllocationDraft> items) {
        List<WeightedCommitmentProfile> out = new ArrayList<>();
        for (FallbackAllocationDraft item : items) {
            WeightedCommitmentProfile derived = WeightedCommitmentProfiles.newWeightedCommitmentProfile(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double deriveWeightedCommitmentProfile(WeightedCommitmentProfile item) {
        return RegionalAllocationItemPolicies.regionalAllocationItemWeight(2, true);
    }
}
