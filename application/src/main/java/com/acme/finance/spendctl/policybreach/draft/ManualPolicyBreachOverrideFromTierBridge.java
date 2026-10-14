package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.spendctl.vendorspend.window.BatchedVendorSpendSchedulePolicies;
import com.acme.finance.spendctl.vendorspend.window.VendorSpendTier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualPolicyBreachOverrideFromTierBridge {
    private ManualPolicyBreachOverrideFromTierBridge() {}

    public static Map<String, Double> summarizeVendorSpendTiersForOverride(List<VendorSpendTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VendorSpendTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ManualPolicyBreachOverride> deriveManualPolicyBreachOverridesFromTier(List<VendorSpendTier> items) {
        List<ManualPolicyBreachOverride> out = new ArrayList<>();
        for (VendorSpendTier item : items) {
            ManualPolicyBreachOverride derived = ManualPolicyBreachOverrides.newManualPolicyBreachOverride(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignManualPolicyBreachOverride(ManualPolicyBreachOverride item) {
        return BatchedVendorSpendSchedulePolicies.normalizeBatchedVendorSpendScheduleCode(item.getCode());
    }
}
