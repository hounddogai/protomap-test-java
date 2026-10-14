package com.acme.finance.fpna.driver.rule;

import com.acme.finance.fpna.variance.preference.RegionalVarianceSlot;
import com.acme.finance.fpna.variance.preference.VariancePreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredDriverBaselineFromSlotBridge {
    private TieredDriverBaselineFromSlotBridge() {}

    public static Map<String, Double> summarizeRegionalVarianceSlotsForBaseline(List<RegionalVarianceSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalVarianceSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<TieredDriverBaseline> deriveTieredDriverBaselinesFromSlot(List<RegionalVarianceSlot> items) {
        List<TieredDriverBaseline> out = new ArrayList<>();
        for (RegionalVarianceSlot item : items) {
            TieredDriverBaseline derived = TieredDriverBaselines.newTieredDriverBaseline(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchTieredDriverBaseline(TieredDriverBaseline item) {
        return VariancePreferencePolicies.classifyVariancePreference(item.projectedTotal());
    }
}
