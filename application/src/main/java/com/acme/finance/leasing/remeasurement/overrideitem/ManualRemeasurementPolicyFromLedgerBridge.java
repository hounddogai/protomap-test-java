package com.acme.finance.leasing.remeasurement.overrideitem;

import com.acme.finance.leasing.remeasurement.plan.LenientRemeasurementLedger;
import com.acme.finance.leasing.remeasurement.plan.StrictRemeasurementPlanPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualRemeasurementPolicyFromLedgerBridge {
    private ManualRemeasurementPolicyFromLedgerBridge() {}

    public static Map<String, Double> summarizeLenientRemeasurementLedgersForPolicy(List<LenientRemeasurementLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientRemeasurementLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<ManualRemeasurementPolicy> deriveManualRemeasurementPoliciesFromLedger(List<LenientRemeasurementLedger> items) {
        List<ManualRemeasurementPolicy> out = new ArrayList<>();
        for (LenientRemeasurementLedger item : items) {
            ManualRemeasurementPolicy derived = ManualRemeasurementPolicies.newManualRemeasurementPolicy(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scoreManualRemeasurementPolicy(ManualRemeasurementPolicy item) {
        return StrictRemeasurementPlanPolicies.strictRemeasurementPlanBucket(item.adjustedExposure());
    }
}
