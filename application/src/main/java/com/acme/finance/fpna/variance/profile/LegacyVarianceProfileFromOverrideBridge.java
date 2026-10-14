package com.acme.finance.fpna.variance.profile;

import com.acme.finance.fpna.variance.template.CappedVarianceTemplatePolicies;
import com.acme.finance.fpna.variance.template.VarianceOverride;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyVarianceProfileFromOverrideBridge {
    private LegacyVarianceProfileFromOverrideBridge() {}

    public static Map<String, Double> summarizeVarianceOverridesForProfile(List<VarianceOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VarianceOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyVarianceProfile> deriveLegacyVarianceProfilesFromOverride(List<VarianceOverride> items) {
        List<LegacyVarianceProfile> out = new ArrayList<>();
        for (VarianceOverride item : items) {
            LegacyVarianceProfile derived = LegacyVarianceProfiles.newLegacyVarianceProfile(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectLegacyVarianceProfile(LegacyVarianceProfile item) {
        return CappedVarianceTemplatePolicies.cappedVarianceTemplateBucket(item.effectiveTotal());
    }
}
