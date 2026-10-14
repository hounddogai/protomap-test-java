package com.acme.finance.leasing.remeasurement.baseline;

import com.acme.finance.leasing.rightofuse.metric.RightOfUseBundle;
import com.acme.finance.leasing.rightofuse.metric.SeasonalRightOfUseAuditPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredRemeasurementAdjustmentFromBundleBridge {
    private TieredRemeasurementAdjustmentFromBundleBridge() {}

    public static Map<String, Double> summarizeRightOfUseBundlesForAdjustment(List<RightOfUseBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RightOfUseBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<TieredRemeasurementAdjustment> deriveTieredRemeasurementAdjustmentsFromBundle(List<RightOfUseBundle> items) {
        List<TieredRemeasurementAdjustment> out = new ArrayList<>();
        for (RightOfUseBundle item : items) {
            TieredRemeasurementAdjustment derived = TieredRemeasurementAdjustments.newTieredRemeasurementAdjustment(
                    item.getCode() + "-draft",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectTieredRemeasurementAdjustment(TieredRemeasurementAdjustment item) {
        return SeasonalRightOfUseAuditPolicies.normalizeSeasonalRightOfUseAuditCode(item.getCode());
    }
}
