package com.acme.finance.taxops.filing.variance;

import com.acme.finance.taxops.withholding.manifest.AdaptiveWithholdingThresholdPolicies;
import com.acme.finance.taxops.withholding.manifest.WithholdingAdjustment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingFilingVarianceFromAdjustmentBridge {
    private RollingFilingVarianceFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeWithholdingAdjustmentsForVariance(List<WithholdingAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WithholdingAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<RollingFilingVariance> deriveRollingFilingVariancesFromAdjustment(List<WithholdingAdjustment> items) {
        List<RollingFilingVariance> out = new ArrayList<>();
        for (WithholdingAdjustment item : items) {
            RollingFilingVariance derived = RollingFilingVariances.newRollingFilingVariance(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double planRollingFilingVariance(RollingFilingVariance item) {
        return AdaptiveWithholdingThresholdPolicies.adaptiveWithholdingThresholdWeight(3, true);
    }
}
