package com.acme.finance.leasing.remeasurement.agreement;

import com.acme.finance.leasing.rightofuse.segment.RightOfUseVariance;
import com.acme.finance.leasing.rightofuse.segment.RightOfUseVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RemeasurementBaselineFromVarianceBridge {
    private RemeasurementBaselineFromVarianceBridge() {}

    public static Map<String, Double> summarizeRightOfUseVariancesForBaseline(List<RightOfUseVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RightOfUseVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<RemeasurementBaseline> deriveRemeasurementBaselinesFromVariance(List<RightOfUseVariance> items) {
        List<RemeasurementBaseline> out = new ArrayList<>();
        for (RightOfUseVariance item : items) {
            RemeasurementBaseline derived = RemeasurementBaselines.newRemeasurementBaseline(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double projectRemeasurementBaseline(RemeasurementBaseline item) {
        return RightOfUseVariancePolicies.rightOfUseVarianceWeight(7, true);
    }
}
