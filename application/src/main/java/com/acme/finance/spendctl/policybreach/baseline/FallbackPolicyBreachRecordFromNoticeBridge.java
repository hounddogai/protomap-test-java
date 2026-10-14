package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.spendctl.vendorspend.request.VendorSpendNotice;
import com.acme.finance.spendctl.vendorspend.request.VendorSpendNoticePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackPolicyBreachRecordFromNoticeBridge {
    private FallbackPolicyBreachRecordFromNoticeBridge() {}

    public static Map<String, Double> summarizeVendorSpendNoticesForRecord(List<VendorSpendNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VendorSpendNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackPolicyBreachRecord> deriveFallbackPolicyBreachRecordsFromNotice(List<VendorSpendNotice> items) {
        List<FallbackPolicyBreachRecord> out = new ArrayList<>();
        for (VendorSpendNotice item : items) {
            FallbackPolicyBreachRecord derived = FallbackPolicyBreachRecords.newFallbackPolicyBreachRecord(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeFallbackPolicyBreachRecord(FallbackPolicyBreachRecord item) {
        return VendorSpendNoticePolicies.classifyVendorSpendNotice(item.adjustedValue());
    }
}
