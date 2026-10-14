package com.acme.finance.credit.rating.cycle;

import com.acme.finance.credit.exposure.defaultexposurebundle.LegacyExposureBundle;
import com.acme.finance.credit.exposure.defaultexposurebundle.LegacyExposureBundlePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveRatingMappingFromBundleBridge {
    private AdaptiveRatingMappingFromBundleBridge() {}

    public static Map<String, Double> summarizeLegacyExposureBundlesForMapping(List<LegacyExposureBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyExposureBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveRatingMapping> deriveAdaptiveRatingMappingsFromBundle(List<LegacyExposureBundle> items) {
        List<AdaptiveRatingMapping> out = new ArrayList<>();
        for (LegacyExposureBundle item : items) {
            AdaptiveRatingMapping derived = AdaptiveRatingMappings.newAdaptiveRatingMapping(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreAdaptiveRatingMapping(AdaptiveRatingMapping item) {
        return LegacyExposureBundlePolicies.classifyLegacyExposureBundle(item.projectedExposure());
    }
}
