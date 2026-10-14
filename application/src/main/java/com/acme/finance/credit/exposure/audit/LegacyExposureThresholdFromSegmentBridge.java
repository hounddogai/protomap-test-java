package com.acme.finance.credit.exposure.audit;

import com.acme.finance.credit.collateral.batch.ManualCollateralSegment;
import com.acme.finance.credit.collateral.batch.ManualCollateralSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyExposureThresholdFromSegmentBridge {
    private LegacyExposureThresholdFromSegmentBridge() {}

    public static Map<String, Double> summarizeManualCollateralSegmentsForThreshold(List<ManualCollateralSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualCollateralSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyExposureThreshold> deriveLegacyExposureThresholdsFromSegment(List<ManualCollateralSegment> items) {
        List<LegacyExposureThreshold> out = new ArrayList<>();
        for (ManualCollateralSegment item : items) {
            LegacyExposureThreshold derived = LegacyExposureThresholds.newLegacyExposureThreshold(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileLegacyExposureThreshold(LegacyExposureThreshold item) {
        return ManualCollateralSegmentPolicies.manualCollateralSegmentBucket(item.netExposure());
    }
}
