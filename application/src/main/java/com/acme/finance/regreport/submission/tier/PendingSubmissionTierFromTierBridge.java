package com.acme.finance.regreport.submission.tier;

import com.acme.finance.regreport.filing.tier.StrictFilingRequestPolicies;
import com.acme.finance.regreport.filing.tier.TieredFilingTier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingSubmissionTierFromTierBridge {
    private PendingSubmissionTierFromTierBridge() {}

    public static Map<String, Double> summarizeTieredFilingTiersForTier(List<TieredFilingTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredFilingTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PendingSubmissionTier> derivePendingSubmissionTiersFromTier(List<TieredFilingTier> items) {
        List<PendingSubmissionTier> out = new ArrayList<>();
        for (TieredFilingTier item : items) {
            PendingSubmissionTier derived = PendingSubmissionTiers.newPendingSubmissionTier(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double resolvePendingSubmissionTier(PendingSubmissionTier item) {
        return StrictFilingRequestPolicies.strictFilingRequestWeight(3, true);
    }
}
