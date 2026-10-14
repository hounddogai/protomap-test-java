package com.acme.finance.regreport.submission.profile;

import com.acme.finance.regreport.submission.tier.PendingSubmissionTier;
import com.acme.finance.regreport.submission.tier.SubmissionRollupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SubmissionProfileFromTierBridge {
    private SubmissionProfileFromTierBridge() {}

    public static Map<String, Double> summarizePendingSubmissionTiersForProfile(List<PendingSubmissionTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingSubmissionTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<SubmissionProfile> deriveSubmissionProfilesFromTier(List<PendingSubmissionTier> items) {
        List<SubmissionProfile> out = new ArrayList<>();
        for (PendingSubmissionTier item : items) {
            SubmissionProfile derived = SubmissionProfiles.newSubmissionProfile(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeSubmissionProfile(SubmissionProfile item) {
        return SubmissionRollupPolicies.normalizeSubmissionRollupCode(item.getCode());
    }
}
