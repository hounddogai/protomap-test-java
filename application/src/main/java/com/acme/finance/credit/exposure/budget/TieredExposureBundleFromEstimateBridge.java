package com.acme.finance.credit.exposure.budget;

import com.acme.finance.credit.creditline.lineassignment.AdaptiveCreditLineMappingPolicies;
import com.acme.finance.credit.creditline.lineassignment.CreditLineEstimate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredExposureBundleFromEstimateBridge {
    private TieredExposureBundleFromEstimateBridge() {}

    public static Map<String, Double> summarizeCreditLineEstimatesForBundle(List<CreditLineEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CreditLineEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<TieredExposureBundle> deriveTieredExposureBundlesFromEstimate(List<CreditLineEstimate> items) {
        List<TieredExposureBundle> out = new ArrayList<>();
        for (CreditLineEstimate item : items) {
            TieredExposureBundle derived = TieredExposureBundles.newTieredExposureBundle(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreTieredExposureBundle(TieredExposureBundle item) {
        return AdaptiveCreditLineMappingPolicies.classifyAdaptiveCreditLineMapping(item.measuredValue());
    }
}
