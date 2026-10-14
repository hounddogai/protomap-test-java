package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.investor.fund.fundmetric.FallbackFundGroup;
import com.acme.finance.investor.fund.fundmetric.FallbackFundGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackDistributionManifestFromGroupBridge {
    private FallbackDistributionManifestFromGroupBridge() {}

    public static Map<String, Double> summarizeFallbackFundGroupsForManifest(List<FallbackFundGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackFundGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackDistributionManifest> deriveFallbackDistributionManifestsFromGroup(List<FallbackFundGroup> items) {
        List<FallbackDistributionManifest> out = new ArrayList<>();
        for (FallbackFundGroup item : items) {
            FallbackDistributionManifest derived = FallbackDistributionManifests.newFallbackDistributionManifest(
                    item.getCode() + "-copy",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planFallbackDistributionManifest(FallbackDistributionManifest item) {
        return FallbackFundGroupPolicies.normalizeFallbackFundGroupCode(item.getCode());
    }
}
