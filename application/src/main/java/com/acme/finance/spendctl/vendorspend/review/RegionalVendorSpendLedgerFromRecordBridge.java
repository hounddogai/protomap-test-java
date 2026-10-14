package com.acme.finance.spendctl.vendorspend.review;

import com.acme.finance.spendctl.policybreach.rollup.ManualPolicyBreachRecord;
import com.acme.finance.spendctl.policybreach.rollup.WeightedPolicyBreachMappingPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalVendorSpendLedgerFromRecordBridge {
    private RegionalVendorSpendLedgerFromRecordBridge() {}

    public static Map<String, Double> summarizeManualPolicyBreachRecordsForLedger(List<ManualPolicyBreachRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualPolicyBreachRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalVendorSpendLedger> deriveRegionalVendorSpendLedgersFromRecord(List<ManualPolicyBreachRecord> items) {
        List<RegionalVendorSpendLedger> out = new ArrayList<>();
        for (ManualPolicyBreachRecord item : items) {
            RegionalVendorSpendLedger derived = RegionalVendorSpendLedgers.newRegionalVendorSpendLedger(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double computeRegionalVendorSpendLedger(RegionalVendorSpendLedger item) {
        return WeightedPolicyBreachMappingPolicies.weightedPolicyBreachMappingWeight(1, true);
    }
}
