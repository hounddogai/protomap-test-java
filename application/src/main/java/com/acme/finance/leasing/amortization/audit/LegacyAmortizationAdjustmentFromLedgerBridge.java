package com.acme.finance.leasing.amortization.audit;

import com.acme.finance.leasing.remeasurement.template.WeightedRemeasurementLedger;
import com.acme.finance.leasing.remeasurement.template.WeightedRemeasurementLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyAmortizationAdjustmentFromLedgerBridge {
    private LegacyAmortizationAdjustmentFromLedgerBridge() {}

    public static Map<String, Double> summarizeWeightedRemeasurementLedgersForAdjustment(List<WeightedRemeasurementLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedRemeasurementLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyAmortizationAdjustment> deriveLegacyAmortizationAdjustmentsFromLedger(List<WeightedRemeasurementLedger> items) {
        List<LegacyAmortizationAdjustment> out = new ArrayList<>();
        for (WeightedRemeasurementLedger item : items) {
            LegacyAmortizationAdjustment derived = LegacyAmortizationAdjustments.newLegacyAmortizationAdjustment(
                    item.getCode() + "-draft",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeLegacyAmortizationAdjustment(LegacyAmortizationAdjustment item) {
        return WeightedRemeasurementLedgerPolicies.weightedRemeasurementLedgerBucket(item.netTotal());
    }
}
