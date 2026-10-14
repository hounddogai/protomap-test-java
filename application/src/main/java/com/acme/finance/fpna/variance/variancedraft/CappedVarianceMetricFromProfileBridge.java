package com.acme.finance.fpna.variance.variancedraft;

import com.acme.finance.fpna.variance.profile.AdaptiveVarianceProfilePolicies;
import com.acme.finance.fpna.variance.profile.LegacyVarianceProfile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedVarianceMetricFromProfileBridge {
    private CappedVarianceMetricFromProfileBridge() {}

    public static Map<String, Double> summarizeLegacyVarianceProfilesForMetric(List<LegacyVarianceProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyVarianceProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CappedVarianceMetric> deriveCappedVarianceMetricsFromProfile(List<LegacyVarianceProfile> items) {
        List<CappedVarianceMetric> out = new ArrayList<>();
        for (LegacyVarianceProfile item : items) {
            CappedVarianceMetric derived = CappedVarianceMetrics.newCappedVarianceMetric(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyCappedVarianceMetricExtra(CappedVarianceMetric item) {
        return AdaptiveVarianceProfilePolicies.normalizeAdaptiveVarianceProfileCode(item.getCode());
    }
}
