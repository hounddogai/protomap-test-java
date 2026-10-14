package com.acme.finance.credit.collateral.forecast;

import com.acme.finance.credit.exposure.defaultexposurebundle.LegacyExposureBundle;
import com.acme.finance.credit.exposure.defaultexposurebundle.LegacyExposureBundlePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CollateralExceptionFromBundleBridge {
    private CollateralExceptionFromBundleBridge() {}

    public static Map<String, Double> summarizeLegacyExposureBundlesForException(List<LegacyExposureBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyExposureBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CollateralException> deriveCollateralExceptionsFromBundle(List<LegacyExposureBundle> items) {
        List<CollateralException> out = new ArrayList<>();
        for (LegacyExposureBundle item : items) {
            CollateralException derived = CollateralExceptions.newCollateralException(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignCollateralException(CollateralException item) {
        return LegacyExposureBundlePolicies.normalizeLegacyExposureBundleCode(item.getCode());
    }
}
