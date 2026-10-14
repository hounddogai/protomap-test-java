package com.acme.finance.leasing.remeasurement.claim;

import com.acme.finance.leasing.renewal.group.RegionalRenewalNotice;
import com.acme.finance.leasing.renewal.group.TieredRenewalGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackRemeasurementRollupFromNoticeBridge {
    private FallbackRemeasurementRollupFromNoticeBridge() {}

    public static Map<String, Double> summarizeRegionalRenewalNoticesForRollup(List<RegionalRenewalNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalRenewalNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackRemeasurementRollup> deriveFallbackRemeasurementRollupsFromNotice(List<RegionalRenewalNotice> items) {
        List<FallbackRemeasurementRollup> out = new ArrayList<>();
        for (RegionalRenewalNotice item : items) {
            FallbackRemeasurementRollup derived = FallbackRemeasurementRollups.newFallbackRemeasurementRollup(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitFallbackRemeasurementRollup(FallbackRemeasurementRollup item) {
        return TieredRenewalGroupPolicies.normalizeTieredRenewalGroupCode(item.getCode());
    }
}
