package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.spendctl.purchasecard.assignment.PurchaseCardPolicyPolicies;
import com.acme.finance.spendctl.purchasecard.assignment.WeightedPurchaseCardRecord;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VendorSpendMappingFromRecordBridge {
    private VendorSpendMappingFromRecordBridge() {}

    public static Map<String, Double> summarizeWeightedPurchaseCardRecordsForMapping(List<WeightedPurchaseCardRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedPurchaseCardRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<VendorSpendMapping> deriveVendorSpendMappingsFromRecord(List<WeightedPurchaseCardRecord> items) {
        List<VendorSpendMapping> out = new ArrayList<>();
        for (WeightedPurchaseCardRecord item : items) {
            VendorSpendMapping derived = VendorSpendMappings.newVendorSpendMapping(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateVendorSpendMapping(VendorSpendMapping item) {
        return PurchaseCardPolicyPolicies.purchaseCardPolicyBucket(item.weightedVolume());
    }
}
