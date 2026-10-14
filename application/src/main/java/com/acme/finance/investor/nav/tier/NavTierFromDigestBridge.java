package com.acme.finance.investor.nav.tier;

import com.acme.finance.investor.fund.summary.FundDigest;
import com.acme.finance.investor.fund.summary.FundProposalPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NavTierFromDigestBridge {
    private NavTierFromDigestBridge() {}

    public static Map<String, Double> summarizeFundDigestsForTier(List<FundDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FundDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<NavTier> deriveNavTiersFromDigest(List<FundDigest> items) {
        List<NavTier> out = new ArrayList<>();
        for (FundDigest item : items) {
            NavTier derived = NavTiers.newNavTier(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeNavTier(NavTier item) {
        return FundProposalPolicies.fundProposalBucket(item.weightedVolume());
    }
}
