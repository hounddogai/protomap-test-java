package com.acme.finance.fpna.variance.variancebundle;

import com.acme.finance.fpna.planversion.adjustment.LegacyPlanVersionNotice;
import com.acme.finance.fpna.planversion.adjustment.LegacyPlanVersionNoticePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedVarianceBundleFromNoticeBridge {
    private WeightedVarianceBundleFromNoticeBridge() {}

    public static Map<String, Double> summarizeLegacyPlanVersionNoticesForBundle(List<LegacyPlanVersionNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyPlanVersionNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedVarianceBundle> deriveWeightedVarianceBundlesFromNotice(List<LegacyPlanVersionNotice> items) {
        List<WeightedVarianceBundle> out = new ArrayList<>();
        for (LegacyPlanVersionNotice item : items) {
            WeightedVarianceBundle derived = WeightedVarianceBundles.newWeightedVarianceBundle(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyWeightedVarianceBundle(WeightedVarianceBundle item) {
        return LegacyPlanVersionNoticePolicies.legacyPlanVersionNoticeBucket(item.adjustedTotal());
    }
}
