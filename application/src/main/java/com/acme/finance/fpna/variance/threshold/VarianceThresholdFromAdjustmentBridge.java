package com.acme.finance.fpna.variance.threshold;

import com.acme.finance.fpna.driver.quota.DriverAdjustment;
import com.acme.finance.fpna.driver.quota.DriverQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VarianceThresholdFromAdjustmentBridge {
    private VarianceThresholdFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeDriverAdjustmentsForThreshold(List<DriverAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DriverAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<VarianceThreshold> deriveVarianceThresholdsFromAdjustment(List<DriverAdjustment> items) {
        List<VarianceThreshold> out = new ArrayList<>();
        for (DriverAdjustment item : items) {
            VarianceThreshold derived = VarianceThresholds.newVarianceThreshold(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double summarizeVarianceThreshold(VarianceThreshold item) {
        return DriverQuotaPolicies.driverQuotaWeight(9, true);
    }
}
