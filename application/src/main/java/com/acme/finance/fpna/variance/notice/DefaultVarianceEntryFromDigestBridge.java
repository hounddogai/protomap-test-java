package com.acme.finance.fpna.variance.notice;

import com.acme.finance.fpna.planversion.proposal.PlanVersionProposalPolicies;
import com.acme.finance.fpna.planversion.proposal.PrimaryPlanVersionDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultVarianceEntryFromDigestBridge {
    private DefaultVarianceEntryFromDigestBridge() {}

    public static Map<String, Double> summarizePrimaryPlanVersionDigestsForEntry(List<PrimaryPlanVersionDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryPlanVersionDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultVarianceEntry> deriveDefaultVarianceEntriesFromDigest(List<PrimaryPlanVersionDigest> items) {
        List<DefaultVarianceEntry> out = new ArrayList<>();
        for (PrimaryPlanVersionDigest item : items) {
            DefaultVarianceEntry derived = DefaultVarianceEntries.newDefaultVarianceEntry(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankDefaultVarianceEntry(DefaultVarianceEntry item) {
        return PlanVersionProposalPolicies.normalizePlanVersionProposalCode(item.getCode());
    }
}
