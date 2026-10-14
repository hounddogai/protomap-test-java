package com.acme.finance.spendctl.policybreach.rollup;

import com.acme.finance.spendctl.vendorspend.spendvariance.FallbackVendorSpendSegmentPolicies;
import com.acme.finance.spendctl.vendorspend.spendvariance.PrimaryVendorSpendBudget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualPolicyBreachRecordFromBudgetBridge {
    private ManualPolicyBreachRecordFromBudgetBridge() {}

    public static Map<String, Double> summarizePrimaryVendorSpendBudgetsForRecord(List<PrimaryVendorSpendBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryVendorSpendBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ManualPolicyBreachRecord> deriveManualPolicyBreachRecordsFromBudget(List<PrimaryVendorSpendBudget> items) {
        List<ManualPolicyBreachRecord> out = new ArrayList<>();
        for (PrimaryVendorSpendBudget item : items) {
            ManualPolicyBreachRecord derived = ManualPolicyBreachRecords.newManualPolicyBreachRecord(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double assignManualPolicyBreachRecord(ManualPolicyBreachRecord item) {
        return FallbackVendorSpendSegmentPolicies.fallbackVendorSpendSegmentWeight(1, true);
    }
}
