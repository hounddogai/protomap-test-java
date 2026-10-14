package com.acme.finance.investor.distribution.allocation;

import com.acme.finance.investor.nav.review.NavBundlePolicies;
import com.acme.finance.investor.nav.review.NavManifest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultDistributionOverrideFromManifestBridge {
    private DefaultDistributionOverrideFromManifestBridge() {}

    public static Map<String, Double> summarizeNavManifestsForOverride(List<NavManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NavManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultDistributionOverride> deriveDefaultDistributionOverridesFromManifest(List<NavManifest> items) {
        List<DefaultDistributionOverride> out = new ArrayList<>();
        for (NavManifest item : items) {
            DefaultDistributionOverride derived = DefaultDistributionOverrides.newDefaultDistributionOverride(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitDefaultDistributionOverride(DefaultDistributionOverride item) {
        return NavBundlePolicies.normalizeNavBundleCode(item.getCode());
    }
}
